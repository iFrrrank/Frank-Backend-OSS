package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.crm.entity.ContactBusinessDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ContactBusinessMapper extends BaseMapperX<ContactBusinessDO> {

    default ContactBusinessDO selectByContactIdAndBusinessId(Long contactId, Long businessId) {
        return selectOne(ContactBusinessDO::getContactId, contactId, ContactBusinessDO::getBusinessId, businessId);
    }
}
