package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.util.number.MoneyUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.BpmProcessInstanceApi;
import com.frank.cloud.module.crm.entity.ContractDO;
import com.frank.cloud.module.crm.entity.ContractProductDO;
import com.frank.cloud.module.crm.entity.bo.PermissionCreateReqBO;
import com.frank.cloud.module.crm.entity.vo.ContractSaveReqVO;
import com.frank.cloud.module.crm.framework.redis.no.CrmNoRedisDAO;
import com.frank.cloud.module.crm.mapper.ContractMapper;
import com.frank.cloud.module.crm.mapper.ContractProductMapper;
import com.frank.cloud.module.crm.service.BusinessService;
import com.frank.cloud.module.crm.service.ContactService;
import com.frank.cloud.module.crm.service.ContractConfigService;
import com.frank.cloud.module.crm.service.ContractService;
import com.frank.cloud.module.crm.service.CustomerService;
import com.frank.cloud.module.crm.service.PermissionService;
import com.frank.cloud.module.crm.service.ProductService;
import com.frank.cloud.module.crm.service.ReceivableService;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import com.frank.cloud.module.enums.CrmPermissionLevelEnum;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.getSumValue;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CONTRACT_NO_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_CONTRACT_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_CONTRACT_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.CRM_CONTRACT_TYPE;

@Service
public class ContractServiceImpl implements ContractService {

    /**
     * BPM 合同审批流程标识
     */
    public static final String BPM_PROCESS_DEFINITION_KEY = "crm-contract-audit";

    @Resource
    private ContractMapper contractMapper;

    @Resource
    private ContractProductMapper contractProductMapper;

    @Resource
    private PermissionService permissionService;

    @Resource
    private ProductService productService;

    @Resource
    private CustomerService customerService;

    @Resource
    private BusinessService businessService;

    @Resource
    private ContactService contactService;

    @Resource
    private ContractConfigService contractConfigService;

    @Resource
    @Lazy
    private ReceivableService receivableService;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private BpmProcessInstanceApi bpmProcessInstanceApi;

    @Resource
    private CrmNoRedisDAO noRedisDAO;

    /**
     * 创建合同
     *
     * @param createReqVO 创建合同请求
     * @param userId      用户 Id
     * @return 合同 Id
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = CRM_CONTRACT_TYPE, subType = CRM_CONTRACT_CREATE_SUB_TYPE, bizNo = "{{#contract.id}}", success = CRM_CONTRACT_CREATE_SUCCESS)
    public Long createContract(ContractSaveReqVO createReqVO, Long userId) {
        // 1.1 校验产品项的有效性
        List<ContractProductDO> contractProducts = validateContractProducts(createReqVO.getProducts());
        // 1.2 校验关联字段
        validateRelationDataExists(createReqVO);
        // 1.3 生成序号
        String no = noRedisDAO.generate(CrmNoRedisDAO.CONTRACT_NO_PREFIX);
        if (contractMapper.selectByNo(no) != null) {
            throw exception(CONTRACT_NO_EXISTS);
        }

        // 2.1 插入合同
        ContractDO contract = BeanUtils.toBean(createReqVO, ContractDO.class).setNo(no);
        calculateTotalPrice(contract, contractProducts);
        contractMapper.insert(contract);
        // 2.2 插入合同关联商品
        if (CollUtil.isNotEmpty(contractProducts)) {
            contractProducts.forEach(item -> item.setContractId(contract.getId()));
            contractProductMapper.insertBatch(contractProducts);
        }

        // 3. 创建数据权限
        permissionService.createPermission(new PermissionCreateReqBO().setUserId(contract.getOwnerUserId())
                .setBizType(CrmBizTypeEnum.CRM_CONTRACT.getType()).setBizId(contract.getId())
                .setLevel(CrmPermissionLevelEnum.OWNER.getLevel()));

        // 4. 记录操作日志上下文
        LogRecordContext.putVariable("contract", contract);
        return contract.getId();
    }

    /**
     * 通过商机 Id 获取关联客户的合同数量
     *
     * @param businessId 商机 Id
     * @return 合同数量
     */
    @Override
    public Long getContractCountByBusinessId(Long businessId) {
        return contractMapper.selectCountByBusinessId(businessId);
    }

    /**
     * 查询属于某个联系人的合同数量
     *
     * @param contactId 联系人 Id
     * @return 合同数量
     */
    @Override
    public Long getContractCountByContactId(Long contactId) {
        return contractMapper.selectCountByContactId(contactId);
    }

    /**
     * 校验合同产品
     *
     * @param list 合同产品列表
     * @return 合同产品列表
     */
    private List<ContractProductDO> validateContractProducts(List<ContractSaveReqVO.Product> list) {
        // 1. 校验产品存在
        productService.validProductList(convertSet(list, ContractSaveReqVO.Product::getProductId));
        // 2. 转化为 ContractProductDO 列表
        return convertList(list, o -> BeanUtils.toBean(o, ContractProductDO.class, item -> item.setTotalPrice(MoneyUtils.priceMultiply(item.getContractPrice(), item.getCount()))));
    }

    /**
     * 校验关联数据是否存在
     *
     * @param reqVO 合同更新请求
     */
    private void validateRelationDataExists(ContractSaveReqVO reqVO) {
        // 1. 校验客户
        if (reqVO.getCustomerId() != null) {
            customerService.validateCustomer(reqVO.getCustomerId());
        }
        // 2. 校验负责人
        if (reqVO.getOwnerUserId() != null) {
            adminUserApi.validateUser(reqVO.getOwnerUserId());
        }
        // 3. 如果有关联商机，则需要校验存在
        if (reqVO.getBusinessId() != null) {
            businessService.validateBusiness(reqVO.getBusinessId());
        }
        // 4. 校验签约相关字段
        if (reqVO.getSignContactId() != null) {
            contactService.validateContact(reqVO.getSignContactId());
        }
        if (reqVO.getSignUserId() != null) {
            adminUserApi.validateUser(reqVO.getSignUserId());
        }
    }

    /**
     * 计算产品总价
     *
     * @param contract         合同
     * @param contractProducts 合同产品
     */
    private void calculateTotalPrice(ContractDO contract, List<ContractProductDO> contractProducts) {
        contract.setTotalProductPrice(getSumValue(contractProducts, ContractProductDO::getTotalPrice, BigDecimal::add, BigDecimal.ZERO));
        BigDecimal discountPrice = MoneyUtils.priceMultiplyPercent(contract.getTotalProductPrice(), contract.getDiscountPercent());
        contract.setTotalPrice(contract.getTotalProductPrice().subtract(discountPrice));
    }
}
