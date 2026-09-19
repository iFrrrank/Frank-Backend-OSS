package com.frank.cloud.module.hrm.service.impl;

import com.frank.cloud.module.hrm.entity.HrmConfigDO;
import com.frank.cloud.module.hrm.mapper.HrmConfigMapper;
import com.frank.cloud.module.hrm.service.HrmConfigService;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;

@Service
@Validated
public class HrmConfigServiceImpl implements HrmConfigService {

    @Resource
    private HrmConfigMapper hrmConfigMapper;

    /**
     * 获取指定类型的配置值列表
     *
     * @param type 配置类型
     * @return 配置值列表
     */
    @Override
    public List<String> getConfigValueList(Integer type) {
        return convertList(hrmConfigMapper.selectListByType(type), HrmConfigDO::getValue);
    }
}
