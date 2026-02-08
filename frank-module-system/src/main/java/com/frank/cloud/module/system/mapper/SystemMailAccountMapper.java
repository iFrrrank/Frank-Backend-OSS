package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.system.entity.SystemMailAccountDO;
import com.frank.cloud.module.system.entity.vo.SystemMailAccountPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SystemMailAccountMapper extends BaseMapperX<SystemMailAccountDO> {

    default PageResult<SystemMailAccountDO> selectPage(SystemMailAccountPageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<SystemMailAccountDO>()
                .likeIfPresent(SystemMailAccountDO::getMail, pageReqVO.getMail())
                .likeIfPresent(SystemMailAccountDO::getUsername, pageReqVO.getUsername()));
    }
}
