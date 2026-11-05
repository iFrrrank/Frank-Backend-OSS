package com.frank.cloud.module.system.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SystemNoticeDO;
import com.frank.cloud.module.system.entity.vo.SystemNoticePageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemNoticeSaveReqVO;
import com.frank.cloud.module.system.mapper.SystemNoticeMapper;
import com.frank.cloud.module.system.service.SystemNoticeService;
import com.google.common.annotations.VisibleForTesting;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.NOTICE_NOT_FOUND;

@Service
public class SystemNoticeServiceImpl implements SystemNoticeService {

    @Resource
    private SystemNoticeMapper noticeMapper;

    /**
     * 创建通知公告
     *
     * @param createReqVO 创建通知公告请求
     * @return 通知公告 Id
     */
    @Override
    public Long createNotice(SystemNoticeSaveReqVO createReqVO) {
        SystemNoticeDO notice = BeanUtils.toBean(createReqVO, SystemNoticeDO.class);
        noticeMapper.insert(notice);
        return notice.getId();
    }

    /**
     * 修改通知公告
     *
     * @param updateReqVO 修改通知公告请求
     */
    @Override
    public void updateNotice(SystemNoticeSaveReqVO updateReqVO) {
        // 校验通知公告是否存在
        validateNoticeExists(updateReqVO.getId());
        // 修改通知公告
        SystemNoticeDO updateObj = BeanUtils.toBean(updateReqVO, SystemNoticeDO.class);
        noticeMapper.updateById(updateObj);
    }

    /**
     * 删除通知公告
     *
     * @param id 通知公告 Id
     */
    @Override
    public void deleteNotice(Long id) {
        // 校验通知公告是否存在
        validateNoticeExists(id);
        // 删除通知公告
        noticeMapper.deleteById(id);
    }

    /**
     * 批量删除通知公告
     *
     * @param ids 通知公告 Ids
     */
    @Override
    public void deleteNoticeList(List<Long> ids) {
        noticeMapper.deleteByIds(ids);
    }

    /**
     * 获取通知公告分页列表
     *
     * @param pageReqVO 通知公告分页请求
     * @return 通知公告分页列表
     */
    @Override
    public PageResult<SystemNoticeDO> getNoticePage(SystemNoticePageReqVO pageReqVO) {
        return noticeMapper.selectPage(pageReqVO);
    }

    /**
     * 获取通知公告
     *
     * @param id 通知公告 Id
     * @return 通知公告
     */
    @Override
    public SystemNoticeDO getNotice(Long id) {
        return noticeMapper.selectById(id);
    }

    /**
     * 校验通知公告是否存在
     *
     * @param id 通知公告 Id
     */
    @VisibleForTesting
    public void validateNoticeExists(Long id) {
        if (id == null) {
            return;
        }
        SystemNoticeDO notice = noticeMapper.selectById(id);
        if (notice == null) {
            throw exception(NOTICE_NOT_FOUND);
        }
    }
}
