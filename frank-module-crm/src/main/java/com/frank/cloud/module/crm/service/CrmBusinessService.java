package com.frank.cloud.module.crm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.crm.entity.CrmBusinessDO;
import com.frank.cloud.module.crm.entity.CrmBusinessProductDO;
import com.frank.cloud.module.crm.entity.CrmBusinessStatusDO;
import com.frank.cloud.module.crm.entity.CrmCustomerDO;
import com.frank.cloud.module.crm.entity.vo.CrmBusinessPageReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmBusinessSaveReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmBusinessTransferReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmBusinessUpdateStatusReqVO;
import com.frank.cloud.module.crm.entity.vo.CrmStatisticsFunnelReqVO;
import com.frank.cloud.module.enums.CrmBusinessEndStatusEnum;

import javax.validation.Valid;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface CrmBusinessService {

    /**
     * 创建商机
     *
     * @param createReqVO 创建商机请求
     * @param userId      用户 Id
     * @return 商机 Id
     */
    Long createBusiness(@Valid CrmBusinessSaveReqVO createReqVO, Long userId);

    /**
     * 更新商机
     *
     * @param updateReqVO 更新商机请求
     */
    void updateBusiness(@Valid CrmBusinessSaveReqVO updateReqVO);

    /**
     * 更新商机状态
     *
     * @param updateStatusReqVO 更新商机状态请求
     */
    void updateBusinessStatus(@Valid CrmBusinessUpdateStatusReqVO updateStatusReqVO);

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
    CrmBusinessDO getBusiness(Long id);

    /**
     * 获取商机状态名称
     *
     * @param endStatus 结束状态
     * @param status    商机状态
     * @return 商机状态名称
     */
    default String getBusinessStatusName(Integer endStatus, CrmBusinessStatusDO status) {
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
    List<CrmBusinessProductDO> getBusinessProductListByBusinessId(Long businessId);

    /**
     * 获取商机分页列表
     * 数据权限：基于 {@link CrmBusinessDO}
     *
     * @param pageReqVO 商机分页请求
     * @param userId    用户 Id
     * @return 商机分页列表
     */
    PageResult<CrmBusinessDO> getBusinessPage(CrmBusinessPageReqVO pageReqVO, Long userId);

    /**
     * 基于指定客户获取商机分页列表
     * 数据权限：基于 {@link CrmCustomerDO} 读取
     *
     * @param pageReqVO 商机分页请求
     * @return 商机分页列表
     */
    PageResult<CrmBusinessDO> getBusinessPageByCustomerId(CrmBusinessPageReqVO pageReqVO);

    /**
     * 获取联系人的商机分页列表
     *
     * @param pageReqVO 商机分页请求
     * @return 商机分页列表
     */
    PageResult<CrmBusinessDO> getBusinessPageByContact(@Valid CrmBusinessPageReqVO pageReqVO);

    /**
     * 商机转移
     *
     * @param reqVO  商机转移请求
     * @param userId 用户 Id
     */
    void transferBusiness(CrmBusinessTransferReqVO reqVO, Long userId);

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
    CrmBusinessDO validateBusiness(Long id);

    /**
     * 获取商机 Map
     *
     * @param ids 商机 Ids
     * @return 商机 Map
     */
    default Map<Long, CrmBusinessDO> getBusinessMap(Collection<Long> ids) {
        return convertMap(getBusinessList(ids), CrmBusinessDO::getId);
    }

    /**
     * 获取商机列表
     *
     * @param ids 商机 Ids
     * @return 商机列表
     */
    List<CrmBusinessDO> getBusinessList(Collection<Long> ids);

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
    List<CrmBusinessDO> getBusinessListByCustomerIdOwnerUserId(Long customerId, Long ownerUserId);

    /**
     * 获得商机列表，基于指定客户
     *
     * @param customerId 客户 Id
     * @return 商机列表
     */
    List<CrmBusinessDO> getBusinessListByCustomerId(Long customerId);

    /**
     * 获得商机列表，基于指定联系人
     *
     * @param contactId 联系人 Id
     * @return 商机列表
     */
    List<CrmBusinessDO> getBusinessListByContact(Long contactId);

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
    PageResult<CrmBusinessDO> getBusinessPageByDate(CrmStatisticsFunnelReqVO pageVO);
}
