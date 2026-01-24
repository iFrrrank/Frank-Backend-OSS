package com.frank.cloud.module.crm.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.crm.entity.FollowUpRecordDO;
import com.frank.cloud.module.crm.entity.bo.FollowUpCreateReqBO;
import com.frank.cloud.module.crm.mapper.FollowUpRecordMapper;
import com.frank.cloud.module.crm.service.BusinessService;
import com.frank.cloud.module.crm.service.ClueService;
import com.frank.cloud.module.crm.service.ContactService;
import com.frank.cloud.module.crm.service.ContractService;
import com.frank.cloud.module.crm.service.CustomerService;
import com.frank.cloud.module.crm.service.FollowUpRecordService;
import com.frank.cloud.module.crm.service.PermissionService;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;

@Service
public class FollowUpRecordServiceImpl implements FollowUpRecordService {

    @Resource
    private FollowUpRecordMapper followUpRecordMapper;

    @Resource
    @Lazy
    private PermissionService permissionService;

    @Resource
    @Lazy
    private BusinessService businessService;

    @Resource
    @Lazy
    private ClueService clueService;

    @Resource
    @Lazy
    private ContactService contactService;

    @Resource
    @Lazy
    private ContractService contractService;

    @Resource
    @Lazy
    private CustomerService customerService;

    /**
     * 删除跟进
     *
     * @param bizType 模块类型
     * @param bizId   模块数据 Id
     */
    @Override
    public void deleteFollowUpRecordByBiz(Integer bizType, Long bizId) {
        followUpRecordMapper.deleteByBiz(bizType, bizId);
    }

    /**
     * 获取跟进记录
     *
     * @param bizType 模块类型
     * @param bizIds  模块数据 Id
     * @return 跟进列表
     */
    @Override
    public List<FollowUpRecordDO> getFollowUpRecordByBiz(Integer bizType, Collection<Long> bizIds) {
        return followUpRecordMapper.selectListByBiz(bizType, bizIds);
    }

    /**
     * 创建更进
     *
     * @param list 创建更进请求
     */
    @Override
    public void createFollowUpRecordBatch(List<FollowUpCreateReqBO> list) {
        if (CollUtil.isEmpty(list)) {
            return;
        }
        followUpRecordMapper.insertBatch(BeanUtils.toBean(list, FollowUpRecordDO.class));
    }
}
