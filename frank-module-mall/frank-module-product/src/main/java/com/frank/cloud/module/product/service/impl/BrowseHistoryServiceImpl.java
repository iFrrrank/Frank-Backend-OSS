package com.frank.cloud.module.product.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.product.entity.BrowseHistoryDO;
import com.frank.cloud.module.product.entity.BrowseHistoryPageReqVO;
import com.frank.cloud.module.product.mapper.BrowseHistoryMapper;
import com.frank.cloud.module.product.service.BrowseHistoryService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class BrowseHistoryServiceImpl implements BrowseHistoryService {

    @Resource
    private BrowseHistoryMapper browseHistoryMapper;

    /**
     * 获取商品浏览记录分页列表
     *
     * @param pageReqVO 商品浏览记录分页请求
     * @return 商品浏览记录分页列表
     */
    @Override
    public PageResult<BrowseHistoryDO> getBrowseHistoryPage(BrowseHistoryPageReqVO pageReqVO) {
        return browseHistoryMapper.selectPage(pageReqVO);
    }
}
