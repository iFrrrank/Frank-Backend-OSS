package com.frank.cloud.module.fms.service;

import com.frank.cloud.module.fms.entity.FmsDigestDO;
import com.frank.cloud.module.fms.entity.vo.FmsDigestSaveReqVO;

import java.util.List;

public interface FmsDigestService {

    /**
     * 创建常用摘要
     *
     * @param createReqVO 创建常用摘要请求
     * @param userId      当前用户 Id
     * @return 常用摘要 Id
     */
    Long createDigest(FmsDigestSaveReqVO createReqVO, Long userId);

    /**
     * 修改常用摘要
     *
     * @param updateReqVO 修改常用摘要请求
     * @param userId      当前用户 Id
     */
    void updateDigest(FmsDigestSaveReqVO updateReqVO, Long userId);

    /**
     * 删除常用摘要
     *
     * @param accountSetId 账套 Id
     * @param id           常用摘要Id
     * @param userId       当前用户 Id
     */
    void deleteDigest(Long accountSetId, Long id, Long userId);

    /**
     * 获取账套常用摘要列表
     *
     * @param accountSetId 账套 Id
     * @param userId       当前用户 Id
     * @return 常用摘要列表
     */
    List<FmsDigestDO> getDigestList(Long accountSetId, Long userId);

    /**
     * 校验并获取常用摘要
     *
     * @param accountSetId 账套 Id
     * @param id           常用摘要Id
     * @return 常用摘要
     */
    FmsDigestDO validateDigestExists(Long accountSetId, Long id);
}
