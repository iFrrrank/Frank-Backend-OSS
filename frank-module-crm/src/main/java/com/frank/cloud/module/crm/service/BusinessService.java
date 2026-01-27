package com.frank.cloud.module.crm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.crm.entity.BusinessDO;
import com.frank.cloud.module.crm.entity.BusinessProductDO;
import com.frank.cloud.module.crm.entity.BusinessStatusDO;
import com.frank.cloud.module.crm.entity.CustomerDO;
import com.frank.cloud.module.crm.entity.vo.BusinessPageReqVO;
import com.frank.cloud.module.crm.entity.vo.BusinessSaveReqVO;
import com.frank.cloud.module.crm.entity.vo.BusinessTransferReqVO;
import com.frank.cloud.module.crm.entity.vo.BusinessUpdateStatusReqVO;
import com.frank.cloud.module.crm.entity.vo.StatisticsFunnelReqVO;
import com.frank.cloud.module.enums.CrmBusinessEndStatusEnum;

import javax.validation.Valid;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface BusinessService {

    /**
     * 创建商机
     *
     * @param createReqVO 创建商机请求
     * @param userId      用户 Id
     * @return 商机 Id
     */
    Long createBusiness(@Valid BusinessSaveReqVO createReqVO, Long userId);

    /**
     * 更新商机
     *
     * @param updateReqVO 更新商机请求
     */
    void updateBusiness(@Valid BusinessSaveReqVO updateReqVO);

    /**
     * 更新商机状态
     *
     * @param updateStatusReqVO 更新商机状态请求
     */
    void updateBusinessStatus(@Valid BusinessUpdateStatusReqVO updateStatusReqVO);

    /**
     * 删除商机
     *
     * @param id 商机 Id
     */
    void deleteBusiness(Long id);

    /**
     * 获取商机详情
     *
     * @param id 商机 Id
     * @return 商机详情
     */
    BusinessDO getBusiness(Long id);

    /**
     * 获取商机状态名称
     *
     * @param endStatus 结束状态
     * @param status    商机状态
     * @return 商机状态名称
     */
    default String getBusinessStatusName(Integer endStatus, BusinessStatusDO status) {
        if (endStatus != null) {
            return CrmBusinessEndStatusEnum.fromStatus(endStatus).getName();
        }
        return status.getName();
    }

    /**
     * 通过商机 Id 获取商机产品列表
     *
     * @param businessId 商机 Id
     * @return 商机产品列表
     */
    List<BusinessProductDO> getBusinessProductListByBusinessId(Long businessId);

    /**
     * 获取商机分页列表
     * 数据权限：基于 {@link BusinessDO}
     *
     * @param pageReqVO 商机分页请求
     * @param userId    用户 Id
     * @return 商机分页列表
     */
    PageResult<BusinessDO> getBusinessPage(BusinessPageReqVO pageReqVO, Long userId);

    /**
     * 基于指定客户获取商机分页列表
     * 数据权限：基于 {@link CustomerDO} 读取
     *
     * @param pageReqVO 商机分页请求
     * @return 商机分页列表
     */
    PageResult<BusinessDO> getBusinessPageByCustomerId(BusinessPageReqVO pageReqVO);

    /**
     * 获取联系人的商机分页列表
     *
     * @param pageReqVO 商机分页请求
     * @return 商机分页列表
     */
    PageResult<BusinessDO> getBusinessPageByContact(@Valid BusinessPageReqVO pageReqVO);

    /**
     * 商机转移
     *
     * @param reqVO  商机转移请求
     * @param userId 用户 Id
     */
    void transferBusiness(BusinessTransferReqVO reqVO, Long userId);

    /**
     * 获取使用指定商机状态组的商机数量
     *
     * @param statusTypeId 商机状态组 Id
     * @return 商机数量
     */
    Long getBusinessCountByStatusTypeId(Long statusTypeId);

    /**
     * 校验商机是否有效
     *
     * @param id 商机 Id
     * @return 商机
     */
    BusinessDO validateBusiness(Long id);

    /**
     * 获取商机 Map
     *
     * @param ids 商机 Ids
     * @return 商机 Map
     */
    default Map<Long, BusinessDO> getBusinessMap(Collection<Long> ids) {
        return convertMap(getBusinessList(ids), BusinessDO::getId);
    }

    /**
     * 获取商机列表
     *
     * @param ids 商机 Ids
     * @return 商机列表
     */
    List<BusinessDO> getBusinessList(Collection<Long> ids);

    /**
     * 获取关联客户的商机数量
     *
     * @param customerId 客户 Id
     * @return 商机数量
     */
    Long getBusinessCountByCustomerId(Long customerId);

    /**
     * 获取商机列表
     *
     * @param customerId  客户 Id
     * @param ownerUserId 负责人 Id
     * @return 商机列表
     */
    List<BusinessDO> getBusinessListByCustomerIdOwnerUserId(Long customerId, Long ownerUserId);

    /**
     * 更新商机相关跟进信息
     *
     * @param id                 商机 Id
     * @param contactNextTime    下次联系时间
     * @param contactLastContent 最后联系内容
     */
    void updateBusinessFollowUp(Long id, LocalDateTime contactNextTime, String contactLastContent);

    /**
     * 更新商机的下次联系时间
     *
     * @param ids             商机 Ids
     * @param contactNextTime 下次联系时间
     */
    void updateBusinessContactNextTime(Collection<Long> ids, LocalDateTime contactNextTime);

    /**
     * 获取商机分页列表，目前用于【数据统计】
     *
     * @param pageVO 商机分页请求
     * @return 商机分页列表
     */
    PageResult<BusinessDO> getBusinessPageByDate(StatisticsFunnelReqVO pageVO);
}
