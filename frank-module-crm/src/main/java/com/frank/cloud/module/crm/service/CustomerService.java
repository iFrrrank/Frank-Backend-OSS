package com.frank.cloud.module.crm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.crm.entity.CustomerDO;
import com.frank.cloud.module.crm.entity.bo.CustomerCreateReqBO;
import com.frank.cloud.module.crm.entity.vo.CustomerImportExcelVO;
import com.frank.cloud.module.crm.entity.vo.CustomerImportReqVO;
import com.frank.cloud.module.crm.entity.vo.CustomerImportRespVO;
import com.frank.cloud.module.crm.entity.vo.CustomerLockReqVO;
import com.frank.cloud.module.crm.entity.vo.CustomerPageReqVO;
import com.frank.cloud.module.crm.entity.vo.CustomerSaveReqVO;
import com.frank.cloud.module.crm.entity.vo.CustomerTransferReqVO;

import javax.validation.Valid;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface CustomerService {

    /**
     * 创建客户
     *
     * @param createReqVO 创建客户请求
     * @param userId      用户编号
     * @return 客户 Id
     */
    Long createCustomer(@Valid CustomerSaveReqVO createReqVO, Long userId);

    /**
     * 创建客户
     *
     * @param customerCreateReq 创建客户请求
     * @param userId            用户 Id
     * @return 客户 Id
     */
    Long createCustomer(CustomerCreateReqBO customerCreateReq, Long userId);

    /**
     * 更新客户
     *
     * @param updateReqVO 更新客户请求
     */
    void updateCustomer(@Valid CustomerSaveReqVO updateReqVO);

    /**
     * 更新客户的成交状态
     *
     * @param id         客户 Id
     * @param dealStatus 成交状态
     */
    void updateCustomerDealStatus(Long id, Boolean dealStatus);

    /**
     * 删除客户
     *
     * @param id 客户 Id
     */
    void deleteCustomer(Long id);

    /**
     * 获取客户详情
     *
     * @param id 客户 Id
     * @return 客户
     */
    CustomerDO getCustomer(Long id);

    /**
     * 校验客户是否存在
     *
     * @param id 客户 Id
     */
    void validateCustomer(Long id);

    /**
     * 获取客户 Map
     *
     * @param ids 客户 Ids
     * @return 客户 Map
     */
    default Map<Long, CustomerDO> getCustomerMap(Collection<Long> ids) {
        return convertMap(getCustomerList(ids), CustomerDO::getId);
    }

    /**
     * 获取客户列表
     *
     * @param ids 客户 Ids
     * @return 客户列表
     */
    List<CustomerDO> getCustomerList(Collection<Long> ids);

    /**
     * 获取客户分页列表
     *
     * @param pageReqVO 客户分页请求
     * @param userId    用户 Id
     * @return 客户分页列表
     */
    PageResult<CustomerDO> getCustomerPage(CustomerPageReqVO pageReqVO, Long userId);

    /**
     * 获取待进入公海客户分页列表
     *
     * @param pageVO 客户分页请求
     * @param userId 用户 Id
     * @return 客户分页列表
     */
    PageResult<CustomerDO> getPutPoolRemindCustomerPage(CustomerPageReqVO pageVO, Long userId);

    /**
     * 获取待进入公海客户数量
     *
     * @param userId 用户 Id
     * @return 客户数量
     */
    Long getPutPoolRemindCustomerCount(Long userId);

    /**
     * 获取今日需联系客户数量
     *
     * @param userId 用户 Id
     * @return 客户数量
     */
    Long getTodayContactCustomerCount(Long userId);

    /**
     * 获取分配给我、待跟进的线索数量的客户数量
     *
     * @param userId 用户 Id
     * @return 提醒数量
     */
    Long getFollowCustomerCount(Long userId);

    /**
     * 批量导入客户
     *
     * @param importCustomers 导入客户列表
     * @param importReqVO     导入客户请求
     * @return 导入客户结果
     */
    CustomerImportRespVO importCustomerList(List<CustomerImportExcelVO> importCustomers, CustomerImportReqVO importReqVO);

    /**
     * 转移客户
     *
     * @param reqVO  转移客户请求
     * @param userId 用户 Id
     */
    void transferCustomer(CustomerTransferReqVO reqVO, Long userId);

    /**
     * 锁定/解锁客户
     *
     * @param lockReqVO 锁定/解锁客户请求
     * @param userId    用户 Id
     */
    void lockCustomer(@Valid CustomerLockReqVO lockReqVO, Long userId);

    /**
     * 数据放入公海
     *
     * @param id 客户 Id
     */
    void putCustomerPool(Long id);

    /**
     * 领取公海客户
     *
     * @param ids         要领取的客户 Ids
     * @param ownerUserId 负责人 Id
     * @param isReceive   是否领取
     */
    void receiveCustomer(List<Long> ids, Long ownerUserId, Boolean isReceive);

    /**
     * 更新客户相关的跟进信息
     *
     * @param id                 客户 Id
     * @param contactNextTime    下次联系时间
     * @param contactLastContent 最后联系内容
     */
    void updateCustomerFollowUp(Long id, LocalDateTime contactNextTime, String contactLastContent);
}
