package com.frank.cloud.module.bpm.mapper;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.mybatis.core.mapper.BaseMapperX;
import com.frank.cloud.framework.mybatis.core.query.QueryWrapperX;
import com.frank.cloud.module.bpm.entity.FormDO;
import com.frank.cloud.module.bpm.entity.vo.FormPageReqVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface FormMapper extends BaseMapperX<FormDO> {

    default PageResult<FormDO> selectPage(FormPageReqVO reqVO) {
        return selectPage(reqVO, new QueryWrapperX<FormDO>()
                .likeIfPresent("name", reqVO.getName())
                .orderByDesc("id"));
    }
}
