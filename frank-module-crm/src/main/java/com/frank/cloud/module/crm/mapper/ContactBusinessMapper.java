package com.frank.cloud.module.crm.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.crm.entity.ContactBusinessDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

@Mapper
public interface ContactBusinessMapper extends BaseMapperX<ContactBusinessDO> {

    default ContactBusinessDO selectByContactIdAndBusinessId(Long contactId, Long businessId) {
        return selectOne(ContactBusinessDO::getContactId, contactId, ContactBusinessDO::getBusinessId, businessId);
    }

    default List<ContactBusinessDO> selectListByContactId(Long contactId) {
        return selectList(ContactBusinessDO::getContactId, contactId);
    }

    default List<ContactBusinessDO> selectListByBusinessId(Long businessId) {
        return selectList(ContactBusinessDO::getBusinessId, businessId);
    }

    default void deleteByContactIdAndBusinessId(Long contactId, Collection<Long> businessIds) {
        delete(new LambdaQueryWrapper<ContactBusinessDO>().eq(ContactBusinessDO::getContactId, contactId).in(ContactBusinessDO::getBusinessId, businessIds));
    }

    default void deleteByBusinessIdAndContactId(Long businessId, List<Long> contactIds) {
        delete(new LambdaQueryWrapper<ContactBusinessDO>().eq(ContactBusinessDO::getBusinessId, businessId).in(ContactBusinessDO::getContactId, contactIds));
    }
}
