package com.frank.cloud.module.fms.service.impl;

import cn.hutool.core.util.ObjUtil;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.fms.entity.FmsDigestDO;
import com.frank.cloud.module.fms.entity.vo.FmsDigestSaveReqVO;
import com.frank.cloud.module.fms.mapper.FmsDigestMapper;
import com.frank.cloud.module.fms.service.FmsAccountSetService;
import com.frank.cloud.module.fms.service.FmsDigestService;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.starter.annotation.LogRecord;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DIGEST_NOT_EXISTS;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_DIGEST_CREATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_DIGEST_CREATE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_DIGEST_DELETE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_DIGEST_DELETE_SUCCESS;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_DIGEST_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_DIGEST_UPDATE_SUB_TYPE;
import static com.frank.cloud.module.constants.LogRecordConstants.FMS_DIGEST_UPDATE_SUCCESS;

@Service
@Validated
public class FmsDigestServiceImpl implements FmsDigestService {

    @Resource
    private FmsDigestMapper digestMapper;

    @Resource
    private FmsAccountSetService accountSetService;

    /**
     * 创建常用摘要
     *
     * @param createReqVO 创建常用摘要请求
     * @param userId      当前用户 Id
     * @return 常用摘要 Id
     */
    @Override
    @LogRecord(type = FMS_DIGEST_TYPE, subType = FMS_DIGEST_CREATE_SUB_TYPE, bizNo = "{{#digestId}}", success = FMS_DIGEST_CREATE_SUCCESS)
    public Long createDigest(FmsDigestSaveReqVO createReqVO, Long userId) {
        // 1. 校验账套写权限
        accountSetService.validateAccountSetWritePermission(createReqVO.getAccountSetId(), userId);

        // 2. 创建常用摘要
        FmsDigestDO digest = BeanUtils.toBean(createReqVO, FmsDigestDO.class).setId(null);
        digestMapper.insert(digest);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("digestId", digest.getId());
        return digest.getId();
    }

    /**
     * 修改常用摘要
     *
     * @param updateReqVO 修改常用摘要请求
     * @param userId      当前用户 Id
     */
    @Override
    @LogRecord(type = FMS_DIGEST_TYPE, subType = FMS_DIGEST_UPDATE_SUB_TYPE, bizNo = "{{#updateReqVO.id}}", success = FMS_DIGEST_UPDATE_SUCCESS)
    public void updateDigest(FmsDigestSaveReqVO updateReqVO, Long userId) {
        // 1.1 校验账套写权限
        accountSetService.validateAccountSetWritePermission(updateReqVO.getAccountSetId(), userId);
        // 1.2 校验常用摘要
        validateDigestExists(updateReqVO.getAccountSetId(), updateReqVO.getId());

        // 2. 更新常用摘要
        digestMapper.updateById(BeanUtils.toBean(updateReqVO, FmsDigestDO.class));
    }

    /**
     * 删除常用摘要
     *
     * @param accountSetId 账套 Id
     * @param id           常用摘要Id
     * @param userId       当前用户 Id
     */
    @Override
    @LogRecord(type = FMS_DIGEST_TYPE, subType = FMS_DIGEST_DELETE_SUB_TYPE, bizNo = "{{#id}}", success = FMS_DIGEST_DELETE_SUCCESS)
    public void deleteDigest(Long accountSetId, Long id, Long userId) {
        // 1.1 校验账套写权限
        accountSetService.validateAccountSetWritePermission(accountSetId, userId);
        // 1.2 校验常用摘要
        FmsDigestDO digest = validateDigestExists(accountSetId, id);

        // 2. 删除常用摘要
        digestMapper.deleteById(id);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable("digest", digest);
    }

    /**
     * 获取账套常用摘要列表
     *
     * @param accountSetId 账套 Id
     * @param userId       当前用户 Id
     * @return 常用摘要列表
     */
    @Override
    public List<FmsDigestDO> getDigestList(Long accountSetId, Long userId) {
        // 1. 校验账套读权限
        accountSetService.validateAccountSetReadPermission(accountSetId, userId);

        // 2. 查询常用摘要列表
        return digestMapper.selectListByAccountSetId(accountSetId);
    }

    /**
     * 校验并获取常用摘要
     *
     * @param accountSetId 账套 Id
     * @param id           常用摘要Id
     * @return 常用摘要
     */
    @Override
    public FmsDigestDO validateDigestExists(Long accountSetId, Long id) {
        FmsDigestDO digest = digestMapper.selectById(id);
        if (digest == null || ObjUtil.notEqual(digest.getAccountSetId(), accountSetId)) {
            throw exception(DIGEST_NOT_EXISTS);
        }
        return digest;
    }
}
