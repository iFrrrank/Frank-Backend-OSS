package com.frank.cloud.module.product.service.impl;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.product.entity.ProductBrowseHistoryDO;
import com.frank.cloud.module.product.entity.ProductBrowseHistoryPageReqVO;
import com.frank.cloud.module.product.mapper.ProductBrowseHistoryMapper;
import com.frank.cloud.module.product.service.ProductBrowseHistoryService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class ProductBrowseHistoryServiceImpl implements ProductBrowseHistoryService {

    @Resource
    private ProductBrowseHistoryMapper browseHistoryMapper;

    /**
     * 获取商品浏览记录分页列表
     *
     * @param pageReqVO 商品浏览记录分页请求
     * @return 商品浏览记录分页列表
     */
    @Override
    public PageResult<ProductBrowseHistoryDO> getBrowseHistoryPage(ProductBrowseHistoryPageReqVO pageReqVO) {
        return browseHistoryMapper.selectPage(pageReqVO);
    }
}
