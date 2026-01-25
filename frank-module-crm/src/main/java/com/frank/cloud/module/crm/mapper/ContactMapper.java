package com.frank.cloud.module.crm.mapper;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.framework.mybatis.core.query.MPJLambdaWrapperX;
import com.frank.cloud.module.crm.entity.ContactDO;
import com.frank.cloud.module.crm.entity.vo.ContactPageReqVO;
import com.frank.cloud.module.crm.util.CrmPermissionUtils;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface ContactMapper extends BaseMapperX<ContactDO> {

    default PageResult<ContactDO> selectPage(ContactPageReqVO pageReqVO, Long userId) {
        MPJLambdaWrapperX<ContactDO> query = new MPJLambdaWrapperX<>();
        // 拼接数据权限的查询条件
        CrmPermissionUtils.appendPermissionCondition(query, CrmBizTypeEnum.CRM_CONTACT.getType(), ContactDO::getId, userId, pageReqVO.getSceneType());
        // 拼接自身的查询条件
        query.selectAll(ContactDO.class)
                .likeIfPresent(ContactDO::getName, pageReqVO.getName())
                .eqIfPresent(ContactDO::getMobile, pageReqVO.getMobile())
                .eqIfPresent(ContactDO::getTelephone, pageReqVO.getTelephone())
                .eqIfPresent(ContactDO::getEmail, pageReqVO.getEmail())
                .eqIfPresent(ContactDO::getQq, pageReqVO.getQq())
                .eqIfPresent(ContactDO::getWechat, pageReqVO.getWechat())
                .orderByDesc(ContactDO::getId);
        return selectJoinPage(pageReqVO, ContactDO.class, query);
    }

    default PageResult<ContactDO> selectPageByCustomerId(ContactPageReqVO pageVO) {
        return selectPage(pageVO, new LambdaQueryWrapperX<ContactDO>()
                .eq(ContactDO::getCustomerId, pageVO.getCustomerId()) // 指定客户 Id
                .likeIfPresent(ContactDO::getName, pageVO.getName())
                .eqIfPresent(ContactDO::getMobile, pageVO.getMobile())
                .eqIfPresent(ContactDO::getTelephone, pageVO.getTelephone())
                .eqIfPresent(ContactDO::getEmail, pageVO.getEmail())
                .eqIfPresent(ContactDO::getQq, pageVO.getQq())
                .eqIfPresent(ContactDO::getWechat, pageVO.getWechat())
                .orderByDesc(ContactDO::getId));
    }

    default PageResult<ContactDO> selectPageByBusinessId(ContactPageReqVO pageVO, Collection<Long> ids) {
        return selectPage(pageVO, new LambdaQueryWrapperX<ContactDO>()
                .in(ContactDO::getId, ids) // 指定联系人 Id
                .likeIfPresent(ContactDO::getName, pageVO.getName())
                .eqIfPresent(ContactDO::getMobile, pageVO.getMobile())
                .eqIfPresent(ContactDO::getTelephone, pageVO.getTelephone())
                .eqIfPresent(ContactDO::getEmail, pageVO.getEmail())
                .eqIfPresent(ContactDO::getQq, pageVO.getQq())
                .eqIfPresent(ContactDO::getWechat, pageVO.getWechat())
                .orderByDesc(ContactDO::getId));
    }

    default List<ContactDO> selectListByCustomerIdOwnerUserId(Long customerId, Long ownerUserId) {
        return selectList(ContactDO::getCustomerId, customerId, ContactDO::getOwnerUserId, ownerUserId);
    }

    default int updateOwnerUserIdByCustomerId(Long customerId, Long ownerUserId) {
        return update(new LambdaUpdateWrapper<ContactDO>().eq(ContactDO::getCustomerId, customerId).set(ContactDO::getOwnerUserId, ownerUserId));
    }

    default List<ContactDO> selectListByCustomerId(Long customerId) {
        return selectList(ContactDO::getCustomerId, customerId);
    }
}
