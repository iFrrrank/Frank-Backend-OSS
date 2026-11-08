package com.frank.cloud.module.fms.service;

import com.frank.cloud.module.fms.entity.FmsClosingSchemeDO;
import com.frank.cloud.module.fms.entity.vo.FmsClosingQueryReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsClosingSchemeRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsClosingSchemeSaveReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsProfitLossSettingsSaveReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsSpecialClosingSettingsSaveReqVO;

import java.util.Collection;
import java.util.List;

public interface FmsClosingSchemeService {

    /**
     * 初始化账套默认结账方案
     *
     * @param accountSetId 账套 Id
     * @param userId       用户 Id
     */
    void initializeDefaultClosingSchemes(Long accountSetId, Long userId);

    /**
     * 获取账套下指定类型的结账方案
     *
     * @param accountSetId 账套 Id
     * @param type         结账业务类型
     * @return 结账方案
     */
    FmsClosingSchemeDO getClosingSchemeByAccountSetIdAndType(Long accountSetId, Integer type);

    /**
     * 校验账套下的结账方案存在
     *
     * @param accountSetId 账套 Id
     * @param id           方案Id
     * @return 结账方案
     */
    FmsClosingSchemeDO validateClosingSchemeExists(Long accountSetId, Long id);

    /**
     * 获取引用指定科目的结账方案数量
     *
     * @param accountSetId 账套 Id
     * @param subjectIds   科目 Ids
     * @return 结账方案数量
     */
    Long getClosingSchemeCountBySubjectIds(Long accountSetId, Collection<Long> subjectIds);

    /**
     * 获取引用指定凭证字的结账方案数量
     *
     * @param accountSetId  账套 Id
     * @param voucherWordId 凭证字 Id
     * @return 结账方案数量
     */
    Long getClosingSchemeCountByVoucherWordId(Long accountSetId, Long voucherWordId);

    /**
     * 保存结转损益设置
     *
     * @param saveReqVO 保存参数请求
     * @param userId    用户 Id
     * @return 方案 Id
     */
    Long saveProfitLossSettings(FmsProfitLossSettingsSaveReqVO saveReqVO, Long userId);

    /**
     * 获取结账方案列表
     *
     * @param queryReqVO 查询参数
     * @param userId     用户 Id
     * @return 结账方案列表
     */
    List<FmsClosingSchemeRespVO> getClosingSchemeList(FmsClosingQueryReqVO queryReqVO, Long userId);

    /**
     * 创建结账方案
     *
     * @param createReqVO 创建参数请求
     * @param userId      用户 Id
     * @return 方案 Id
     */
    Long createClosingScheme(FmsClosingSchemeSaveReqVO createReqVO, Long userId);

    /**
     * 更新结账方案
     *
     * @param updateReqVO 更新参数请求
     * @param userId      用户 Id
     */
    void updateClosingScheme(FmsClosingSchemeSaveReqVO updateReqVO, Long userId);

    /**
     * 更新专用结转设置
     *
     * @param updateReqVO 更新参数请求
     * @param userId      用户 Id
     */
    void updateSpecialClosingSettings(FmsSpecialClosingSettingsSaveReqVO updateReqVO, Long userId);

    /**
     * 删除结账方案
     *
     * @param accountSetId 账套 Id
     * @param id           方案Id
     * @param userId       用户 Id
     */
    void deleteClosingScheme(Long accountSetId, Long id, Long userId);
}
