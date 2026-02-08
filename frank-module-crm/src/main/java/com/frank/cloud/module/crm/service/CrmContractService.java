package com.frank.cloud.module.crm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.crm.entity.CrmBusinessDO;
import com.frank.cloud.module.crm.entity.CrmContractDO;
import com.frank.cloud.module.crm.entity.CrmContractProductDO;
import com.frank.cloud.module.crm.entity.CrmCustomerDO;
import com.frank.cloud.module.crm.entity.vo.CrmContractPageReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmContractSaveReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmContractTransferReqVO;

import javax.validation.Valid;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface CrmContractService {

    /**
     * 创建合同
     *
     * @param createReqVO 创建合同请求
     * @param userId      用户 Id
     * @return 合同 Id
     */
    Long createContract(@Valid CrmContractSaveReqVO createReqVO, Long userId);

    /**
     * 更新合同
     *
     * @param updateReqVO 更新合同请求
     */
    void updateContract(@Valid CrmContractSaveReqVO updateReqVO);

    /**
     * 删除合同
     *
     * @param id 合同 Id
     */
    void deleteContract(Long id);

    /**
     * 获取合同
     *
     * @param id 合同 Id
     * @return 合同
     */
    CrmContractDO getContract(Long id);

    /**
     * 获取合同分页列表
     * 数据权限：基于 {@link CrmContractDO} 读取
     *
     * @param pageReqVO 合同分页请求
     * @param userId    用户 Id
     * @return 合同分页列表
     */
    PageResult<CrmContractDO> getContractPage(CrmContractPageReqVO pageReqVO, Long userId);

    /**
     * 通过商机 Id 获取关联客户的合同数量
     *
     * @param businessId 商机 Id
     * @return 合同数量
     */
    Long getContractCountByBusinessId(Long businessId);

    /**
     * 查询属于某个联系人的合同数量
     *
     * @param contactId 联系人 Id
     * @return 合同数量
     */
    Long getContractCountByContactId(Long contactId);

    /**
     * 通过合同 Id 获取合同的产品列表
     *
     * @param contactId 合同 Id
     * @return 产品列表
     */
    List<CrmContractProductDO> getContractProductListByContractId(Long contactId);

    /**
     * 获取指定客户的合同分页列表
     * 数据权限：基于 {@link CrmCustomerDO} 读取
     *
     * @param pageReqVO 合同分页请求
     * @return 合同分页列表
     */
    PageResult<CrmContractDO> getContractPageByCustomerId(CrmContractPageReqVO pageReqVO);

    /**
     * 获取指定商机的合同分页列表
     * 数据权限：基于 {@link CrmBusinessDO} 读取
     *
     * @param pageReqVO 合同分页请求
     * @return 合同分页列表
     */
    PageResult<CrmContractDO> getContractPageByBusinessId(CrmContractPageReqVO pageReqVO);

    /**
     * 合同转移
     *
     * @param reqVO  合同转移请求
     * @param userId 用户 Id
     */
    void transferContract(CrmContractTransferReqVO reqVO, Long userId);

    /**
     * 提交合同审批
     *
     * @param id     合同 Id
     * @param userId 用户 Id
     */
    void submitContract(Long id, Long userId);

    /**
     * 获取待审核合同数量
     *
     * @param userId 用户 Id
     * @return 待审核合同数量
     */
    Long getAuditContractCount(Long userId);

    /**
     * 获取即将到期（提醒）的合同数量
     *
     * @param userId 用户 Id
     * @return 即将到期（提醒）的合同数量
     */
    Long getRemindContractCount(Long userId);

    /**
     * 获取关联客户的合同数量
     *
     * @param customerId 客户 Id
     * @return 合同数量
     */
    Long getContractCountByCustomerId(Long customerId);

    /**
     * 获取合同列表
     *
     * @param customerId  客户 Id
     * @param ownerUserId 负责人 Id
     * @return 合同列表
     */
    List<CrmContractDO> getContractListByCustomerIdOwnerUserId(Long customerId, Long ownerUserId);

    /**
     * 更新合同相关的更进信息
     *
     * @param id                 合同 Id
     * @param contactNextTime    下次联系时间
     * @param contactLastContent 最后联系内容
     */
    void updateContractFollowUp(Long id, LocalDateTime contactNextTime, String contactLastContent);

    /**
     * 校验合同是否合法
     *
     * @param contractId 合同 Id
     * @return 合同
     */
    CrmContractDO validateContract(Long contractId);

    /**
     * 获取合同 Map
     *
     * @param ids 合同 Ids
     * @return 合同 Map
     */
    default Map<Long, CrmContractDO> getContractMap(Collection<Long> ids) {
        return convertMap(getContractList(ids), CrmContractDO::getId);
    }

    /**
     * 获取合同列表
     *
     * @param ids 合同 Ids
     * @return 合同列表
     */
    List<CrmContractDO> getContractList(Collection<Long> ids);
}
