package com.frank.cloud.module.crm.mapper;

import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.module.crm.entity.BusinessStatusDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BusinessStatusMapper extends BaseMapperX<BusinessStatusDO> {

    default List<BusinessStatusDO> selectListByTypeId(Long typeId) {
        return selectList(BusinessStatusDO::getTypeId, typeId);
    }

    default BusinessStatusDO selectByTypeIdAndId(Long statusTypeId, Long statusId) {
        return selectOne(BusinessStatusDO::getTypeId, statusTypeId, BusinessStatusDO::getId, statusId);
    }

    default void deleteByTypeId(Long typeId) {
        delete(BusinessStatusDO::getTypeId, typeId);
    }
}
