package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.MPJLambdaWrapperX;
import com.frank.cloud.module.crm.entity.ContactDO;
import com.frank.cloud.module.crm.entity.vo.ContactPageReqVO;
import com.frank.cloud.module.crm.util.CrmPermissionUtils;
import com.frank.cloud.module.enums.CrmBizTypeEnum;
import org.apache.ibatis.annotations.Mapper;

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
}
