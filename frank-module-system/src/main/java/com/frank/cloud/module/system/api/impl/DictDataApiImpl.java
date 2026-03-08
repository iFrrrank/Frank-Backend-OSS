package com.frank.cloud.module.system.api.impl;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.DictDataApi;
import com.frank.cloud.module.api.dto.DictDataRespDTO;
import com.frank.cloud.module.system.entity.SystemDictDataDO;
import com.frank.cloud.module.system.service.SystemDictDataService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@Validated
public class DictDataApiImpl implements DictDataApi {

    @Resource
    private SystemDictDataService dictDataService;

    @Override
    public CommonResult<List<DictDataRespDTO>> getDictDataList(String dictType) {
        List<SystemDictDataDO> list = dictDataService.getDictDataListByDictType(dictType);
        return success(BeanUtils.toBean(list, DictDataRespDTO.class));
    }
}
