package com.frank.cloud.module.hrm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.hrm.entity.HrmRecruitPostDO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitPostPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitPostSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitPostStatusReqVO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

public interface HrmRecruitPostService {

    /**
     * 创建招聘职位
     *
     * @param createReqVO 创建招聘职位请求
     * @return 招聘职位 Id
     */
    Long createRecruitPost(HrmRecruitPostSaveReqVO createReqVO);

    /**
     * 更新招聘职位
     *
     * @param updateReqVO 更新招聘职位请求
     */
    void updateRecruitPost(HrmRecruitPostSaveReqVO updateReqVO);

    /**
     * 获取招聘职位
     *
     * @param id 招聘职位 Id
     * @return 招聘职位详情
     */
    HrmRecruitPostDO getRecruitPost(Long id);

    /**
     * 校验招聘职位是否存在
     *
     * @param id 招聘职位编号
     * @return 招聘职位
     */
    HrmRecruitPostDO validateRecruitPostExists(Long id);

    /**
     * 获取招聘职位列表
     *
     * @param ids 招聘职位编号集合
     * @return 招聘职位列表
     */
    List<HrmRecruitPostDO> getRecruitPostList(Collection<Long> ids);

    /**
     * 获取招聘职位 Map
     *
     * @param ids 招聘职位编号集合
     * @return 招聘职位 Map
     */
    default Map<Long, HrmRecruitPostDO> getRecruitPostMap(Collection<Long> ids) {
        return convertMap(getRecruitPostList(ids), HrmRecruitPostDO::getId);
    }

    /**
     * 获取招聘职位分页列表
     *
     * @param pageReqVO 招聘职位分页请求
     * @return 招聘职位分页列表
     */
    PageResult<HrmRecruitPostDO> getRecruitPostPage(HrmRecruitPostPageReqVO pageReqVO);

    /**
     * 获取招聘职位精简列表
     *
     * @return 招聘职位精简列表
     */
    List<HrmRecruitPostDO> getRecruitPostSimpleList();

    /**
     * 更新招聘职位状态
     *
     * @param reqVO 更新招聘职位状态请求
     */
    void updateRecruitPostStatus(HrmRecruitPostStatusReqVO reqVO);

    /**
     * 获取招聘职位状态统计列表
     *
     * @param pageReqVO 获取招聘职位状态数量请求
     * @return 状态与数量的映射
     */
    Map<Integer, Long> getRecruitPostStatusCount(HrmRecruitPostPageReqVO pageReqVO);
}
