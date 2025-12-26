package com.frank.cloud.module.system.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.NoticeDO;
import com.frank.cloud.module.system.entity.vo.NoticePageReqVO;
import com.frank.cloud.module.system.entity.vo.NoticeSaveReqVO;
import com.frank.cloud.module.system.mapper.NoticeMapper;
import com.frank.cloud.module.system.service.NoticeService;
import com.google.common.annotations.VisibleForTesting;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.NOTICE_NOT_FOUND;

@Service
public class NoticeServiceImpl implements NoticeService {

    @Resource
    private NoticeMapper noticeMapper;

    /**
     * 创建通知公告
     *
     * @param createReqVO 创建通知公告请求
     * @return 通知公告 Id
     */
    @Override
    public Long createNotice(NoticeSaveReqVO createReqVO) {
        NoticeDO notice = BeanUtils.toBean(createReqVO, NoticeDO.class);
        noticeMapper.insert(notice);
        return notice.getId();
    }

    /**
     * 修改通知公告
     *
     * @param updateReqVO 修改通知公告请求
     */
    @Override
    public void updateNotice(NoticeSaveReqVO updateReqVO) {
        // 校验通知公告是否存在
        validateNoticeExists(updateReqVO.getId());
        // 修改通知公告
        NoticeDO updateObj = BeanUtils.toBean(updateReqVO, NoticeDO.class);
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
     * 获取通知公告分页列表
     *
     * @param pageReqVO 通知公告分页请求
     * @return 通知公告分页列表
     */
    @Override
    public PageResult<NoticeDO> getNoticePage(NoticePageReqVO pageReqVO) {
        return noticeMapper.selectPage(pageReqVO);
    }

    /**
     * 获取通知公告
     *
     * @param id 通知公告 Id
     * @return 通知公告
     */
    @Override
    public NoticeDO getNotice(Long id) {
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
        NoticeDO notice = noticeMapper.selectById(id);
        if (notice == null) {
            throw exception(NOTICE_NOT_FOUND);
        }
    }
}
