package com.frank.cloud.module.fms.service;

import com.frank.cloud.module.fms.entity.FmsSubjectDO;
import com.frank.cloud.module.fms.entity.vo.FmsSubjectDeleteReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsSubjectImportExcelVO;
import com.frank.cloud.module.fms.entity.vo.FmsSubjectImportRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsSubjectListReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsSubjectSaveReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsSubjectStatusReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsSubjectUsageRespVO;

import java.util.List;

public interface FmsSubjectService {

    /**
     * 初始化账套会计科目
     *
     * @param accountSetId 账套 Id
     */
    void initializeDefaultSubjects(Long accountSetId);

    /**
     * 创建会计科目
     *
     * @param createReqVO 创建会计科目请求
     * @param userId      当前用户 Id
     * @return 科目 Id
     */
    Long createSubject(FmsSubjectSaveReqVO createReqVO, Long userId);

    /**
     * 更新会计科目
     *
     * @param updateReqVO 更新会计科目请求
     * @param userId      当前用户 Id
     */
    void updateSubject(FmsSubjectSaveReqVO updateReqVO, Long userId);

    /**
     * 删除会计科目
     *
     * @param deleteReqVO 删除信息
     * @param userId      当前用户 Id
     */
    void deleteSubjectList(FmsSubjectDeleteReqVO deleteReqVO, Long userId);

    /**
     * 更新会计科目状态
     *
     * @param statusReqVO 状态更新信息
     * @param userId      当前用户 Id
     */
    void updateSubjectStatus(FmsSubjectStatusReqVO statusReqVO, Long userId);

    /**
     * 获取会计科目
     *
     * @param accountSetId 账套 Id
     * @param id           科目 Id
     * @param userId       当前用户 Id
     * @return 会计科目
     */
    FmsSubjectDO getSubject(Long accountSetId, Long id, Long userId);

    /**
     * 获取会计科目使用情况
     *
     * @param accountSetId 账套 Id
     * @param id           科目 Id
     * @param userId       当前用户 Id
     * @return 科目使用情况
     */
    FmsSubjectUsageRespVO getSubjectUsage(Long accountSetId, Long id, Long userId);

    /**
     * 获取账套下的会计科目列表
     *
     * @param accountSetId 账套 Id
     * @param type         科目类型
     * @param userId       当前用户 Id
     * @return 会计科目列表
     */
    List<FmsSubjectDO> getSubjectList(Long accountSetId, Integer type, Long userId);

    /**
     * 获取账套下的会计科目列表
     *
     * @param listReqVO 列表查询条件
     * @param userId    当前用户 Id
     * @return 会计科目列表
     */
    List<FmsSubjectDO> getSubjectList(FmsSubjectListReqVO listReqVO, Long userId);

    /**
     * 获取科目及其所有下级科目 Id
     *
     * @param accountSetId 账套 Id
     * @param id           科目 Id
     * @return 科目 Id数组
     */
    List<Long> getSubjectIdListWithChildren(Long accountSetId, Long id);

    /**
     * 获取使用辅助核算类别的会计科目数量
     *
     * @param accountSetId    账套 Id
     * @param auxiliaryTypeId 辅助核算类别 Id
     * @return 会计科目数量
     */
    Long getSubjectCountByAuxiliaryTypeId(Long accountSetId, Long auxiliaryTypeId);

    /**
     * 获取使用币别的会计科目数量
     *
     * @param accountSetId 账套 Id
     * @param currencyId   币别 Id
     * @return 会计科目数量
     */
    Long getSubjectCountByCurrencyId(Long accountSetId, Long currencyId);

    /**
     * 按新的编码规则扩展会计科目编码
     *
     * @param accountSetId 账套 Id
     * @param oldRules     原编码规则
     * @param newRules     新编码规则
     */
    void expandSubjectCodes(Long accountSetId, List<Integer> oldRules, List<Integer> newRules);

    /**
     * 导入会计科目
     *
     * @param accountSetId   账套 Id
     * @param importSubjects 导入数据
     * @param userId         当前用户 Id
     * @return 导入结果
     */
    FmsSubjectImportRespVO importSubjectList(Long accountSetId, List<FmsSubjectImportExcelVO> importSubjects, Long userId);
}
