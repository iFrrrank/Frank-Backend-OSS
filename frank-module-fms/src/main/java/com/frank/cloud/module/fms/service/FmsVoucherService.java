package com.frank.cloud.module.fms.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.fms.entity.FmsAuxiliaryCombinationDO;
import com.frank.cloud.module.fms.entity.FmsSubjectDO;
import com.frank.cloud.module.fms.entity.FmsVoucherDO;
import com.frank.cloud.module.fms.entity.FmsVoucherEntryDO;
import com.frank.cloud.module.fms.entity.vo.FmsVoucherAttachmentUpdateReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsVoucherImportExcelVO;
import com.frank.cloud.module.fms.entity.vo.FmsVoucherImportRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsVoucherImportTemplateVO;
import com.frank.cloud.module.fms.entity.vo.FmsVoucherMoveReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsVoucherPageReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsVoucherSaveReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsVoucherStatisticsReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsVoucherStatisticsRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsVoucherSubjectAmountVO;
import com.frank.cloud.module.fms.entity.vo.FmsVoucherTidyReqVO;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMultiMap;

public interface FmsVoucherService {

    /**
     * 创建凭证
     *
     * @param createReqVO 创建凭证请求
     * @param userId      用户 Id
     * @return 凭证 Id
     */
    Long createVoucher(FmsVoucherSaveReqVO createReqVO, Long userId);

    /**
     * 更新凭证
     *
     * @param updateReqVO 更新凭证请求
     * @param userId      用户 Id
     */
    void updateVoucher(FmsVoucherSaveReqVO updateReqVO, Long userId);

    /**
     * 更新凭证附件
     *
     * @param updateReqVO 更新凭证附件请求
     * @param userId      用户 Id
     */
    void updateVoucherAttachments(FmsVoucherAttachmentUpdateReqVO updateReqVO, Long userId);

    /**
     * 删除凭证
     *
     * @param accountSetId 账套 Id
     * @param ids          凭证 Ids
     * @param userId       用户 Id
     */
    void deleteVoucherList(Long accountSetId, List<Long> ids, Long userId);

    /**
     * 更新凭证审核状态
     *
     * @param accountSetId 账套 Id
     * @param ids          凭证 Ids
     * @param status       审核状态
     * @param userId       用户 Id
     */
    void updateVoucherReviewStatus(Long accountSetId, List<Long> ids, Integer status, Long userId);

    /**
     * 整理凭证号
     *
     * @param tidyReqVO 整理凭证请求
     * @param userId    用户 Id
     */
    void tidyVoucher(FmsVoucherTidyReqVO tidyReqVO, Long userId);

    /**
     * 移动凭证号
     *
     * @param moveReqVO 移动凭证号
     * @param userId    用户 Id
     */
    void moveVoucher(FmsVoucherMoveReqVO moveReqVO, Long userId);

    /**
     * 获取凭证
     *
     * @param accountSetId 账套 Id
     * @param id           凭证 Id
     * @param userId       用户 Id
     * @return 凭证
     */
    FmsVoucherDO getVoucher(Long accountSetId, Long id, Long userId);

    /**
     * 获取凭证分页列表
     *
     * @param pageReqVO 凭证分页请求
     * @param userId    用户 Id
     * @return 凭证分页列表
     */
    PageResult<FmsVoucherDO> getVoucherPage(FmsVoucherPageReqVO pageReqVO, Long userId);

    /**
     * 获取指定期间的凭证列表
     *
     * @param accountSetId 账套 Id
     * @param beginTime    开始时间
     * @param endTime      结束时间，不包含
     * @return 凭证列表
     */
    List<FmsVoucherDO> getVoucherListByPeriod(Long accountSetId, LocalDateTime beginTime, LocalDateTime endTime);

    /**
     * 获取凭证分录列表
     *
     * @param voucherIds 凭证 Ids
     * @return 凭证分录列表
     */
    List<FmsVoucherEntryDO> getVoucherEntryList(Collection<Long> voucherIds);

    /**
     * 获取指定凭证的科目发生额
     *
     * @param voucherIds 凭证 Ids
     * @return 科目发生额列表
     */
    List<FmsVoucherSubjectAmountVO> getVoucherSubjectAmountList(Collection<Long> voucherIds);

    /**
     * 获取凭证分录 Map
     *
     * @param voucherIds 凭证 Ids
     * @return 凭证分录 Map
     */
    default Map<Long, List<FmsVoucherEntryDO>> getVoucherEntryMap(Collection<Long> voucherIds) {
        return convertMultiMap(getVoucherEntryList(voucherIds), FmsVoucherEntryDO::getVoucherId);
    }

    /**
     * 获取使用指定科目的凭证分录数量
     *
     * @param accountSetId 账套 Id
     * @param subjectIds   科目 Ids
     * @return 凭证分录数量
     */
    Long getVoucherEntryCountBySubjectIds(Long accountSetId, Collection<Long> subjectIds);

    /**
     * 获取指定科目包含数量数据的凭证分录数量
     *
     * @param accountSetId 账套 Id
     * @param subjectIds   科目 Ids
     * @return 凭证分录数量
     */
    Long getVoucherEntryQuantityCountBySubjectIds(Long accountSetId, Collection<Long> subjectIds);

    /**
     * 迁移科目的凭证分录
     *
     * @param accountSetId  账套 Id
     * @param subjectId     科目 Id
     * @param targetSubject 目标科目
     */
    void updateVoucherEntrySubject(Long accountSetId, Long subjectId, FmsSubjectDO targetSubject);

    /**
     * 迁移科目凭证分录的辅助核算
     *
     * @param accountSetId 账套 Id
     * @param subjectId    科目 Id
     * @param combination  辅助核算组合
     */
    void migrateVoucherEntryAuxiliaries(Long accountSetId, Long subjectId, FmsAuxiliaryCombinationDO combination);

    /**
     * 获取使用指定辅助核算项目的凭证分录数量
     *
     * @param accountSetId     账套 Id
     * @param auxiliaryItemIds 辅助核算项目 Ids
     * @return 凭证分录数量
     */
    Long getVoucherEntryCountByAuxiliaryItemIds(Long accountSetId, Collection<Long> auxiliaryItemIds);

    /**
     * 获取使用指定辅助核算类别的凭证分录数量
     *
     * @param accountSetId    账套 Id
     * @param auxiliaryTypeId 辅助核算类别 Id
     * @return 凭证分录数量
     */
    Long getVoucherEntryCountByAuxiliaryTypeId(Long accountSetId, Long auxiliaryTypeId);

    /**
     * 获取使用指定凭证字的凭证数量
     *
     * @param accountSetId  账套 Id
     * @param voucherWordId 凭证字 Id
     * @return 凭证数量
     */
    Long getVoucherCountByVoucherWordId(Long accountSetId, Long voucherWordId);

    /**
     * 获取下一个凭证号
     *
     * @param accountSetId  账套 Id
     * @param voucherWordId 凭证字 Id
     * @param voucherTime   凭证日期
     * @param userId        用户 Id
     * @return 下一个凭证号
     */
    Integer getNextVoucherNumber(Long accountSetId, Long voucherWordId, LocalDateTime voucherTime, Long userId);

    /**
     * 获取凭证导入模板数据
     *
     * @param accountSetId 账套 Id
     * @param userId       用户 Id
     * @return 导入模板数据
     */
    FmsVoucherImportTemplateVO getVoucherImportTemplateData(Long accountSetId, Long userId);

    /**
     * 导入凭证
     *
     * @param accountSetId 账套 Id
     * @param rows         导入分录数组
     * @param userId       用户 Id
     * @return 导入结果
     */
    FmsVoucherImportRespVO importVoucher(Long accountSetId, List<FmsVoucherImportExcelVO> rows, Long userId);

    /**
     * 获取凭证汇总
     *
     * @param queryReqVO 查询条件
     * @param userId     用户 Id
     * @return 凭证汇总
     */
    List<FmsVoucherStatisticsRespVO> getVoucherStatisticsList(FmsVoucherStatisticsReqVO queryReqVO, Long userId);
}
