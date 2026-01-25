package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.lang.Assert;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.crm.entity.CustomerLimitConfigDO;
import com.frank.cloud.module.crm.mapper.CustomerLimitConfigMapper;
import com.frank.cloud.module.crm.service.CustomerLimitConfigService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class CustomerLimitConfigServiceImpl implements CustomerLimitConfigService {

    @Resource
    private CustomerLimitConfigMapper customerLimitConfigMapper;

    @Resource
    private DeptApi deptApi;

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 查询用户对应的配置列表
     *
     * @param type   类型
     * @param userId 用户 Id
     * @return 客户限制配置
     */
    @Override
    public List<CustomerLimitConfigDO> getCustomerLimitConfigListByUserId(Integer type, Long userId) {
        AdminUserRespDTO user = adminUserApi.getUser(userId).getCheckedData();
        Assert.notNull(user, "用户({})不存在", userId);
        return customerLimitConfigMapper.selectListByTypeAndUserIdAndDeptId(type, userId, user.getDeptId());
    }
}
