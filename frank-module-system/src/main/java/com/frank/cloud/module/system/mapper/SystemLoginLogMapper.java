package com.frank.cloud.module.system.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.frank.cloud.module.enums.LoginResultEnum;
import com.frank.cloud.module.system.entity.SystemLoginLogDO;
import com.frank.cloud.module.system.entity.vo.SystemLoginLogPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SystemLoginLogMapper extends BaseMapperX<SystemLoginLogDO> {

    default PageResult<SystemLoginLogDO> selectPage(SystemLoginLogPageReqVO reqVO) {
        LambdaQueryWrapperX<SystemLoginLogDO> query = new LambdaQueryWrapperX<SystemLoginLogDO>()
                .likeIfPresent(SystemLoginLogDO::getUserIp, reqVO.getUserIp())
                .likeIfPresent(SystemLoginLogDO::getUsername, reqVO.getUsername())
                .betweenIfPresent(SystemLoginLogDO::getCreateTime, reqVO.getCreateTime());
        if (Boolean.TRUE.equals(reqVO.getStatus())) {
            query.eq(SystemLoginLogDO::getResult, LoginResultEnum.SUCCESS.getResult());
        } else if (Boolean.FALSE.equals(reqVO.getStatus())) {
            query.gt(SystemLoginLogDO::getResult, LoginResultEnum.SUCCESS.getResult());
        }
        query.orderByDesc(SystemLoginLogDO::getId); // 降序
        return selectPage(reqVO, query);
    }
}
