package com.frank.cloud.module.hrm.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.module.hrm.entity.HrmConfigDO;
import com.frank.cloud.module.hrm.mapper.HrmConfigMapper;
import com.frank.cloud.module.hrm.service.HrmConfigService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.ArrayList;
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

    /**
     * 替换指定类型的配置值列表
     *
     * @param type   配置类型
     * @param values 配置值列表
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void replaceConfigValueList(Integer type, List<String> values) {
        // 1. 删除原配置
        hrmConfigMapper.deleteByType(type);
        if (CollUtil.isEmpty(values)) {
            return;
        }

        // 2. 保存新配置
        List<HrmConfigDO> configs = new ArrayList<>(values.size());
        for (int i = 0; i < values.size(); i++) {
            configs.add(HrmConfigDO.builder().type(type).value(values.get(i)).sort(i + 1).build());
        }
        hrmConfigMapper.insertBatch(configs);
    }
}
