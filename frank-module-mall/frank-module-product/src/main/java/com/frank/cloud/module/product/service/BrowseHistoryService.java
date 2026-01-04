package com.frank.cloud.module.product.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.product.entity.BrowseHistoryDO;
import com.frank.cloud.module.product.entity.BrowseHistoryPageReqVO;

import javax.validation.Valid;

public interface BrowseHistoryService {

    /**
     * 获取商品浏览记录分页列表
     *
     * @param pageReqVO 商品浏览记录分页请求
     * @return 商品浏览记录分页列表
     */
    PageResult<BrowseHistoryDO> getBrowseHistoryPage(@Valid BrowseHistoryPageReqVO pageReqVO);
}
