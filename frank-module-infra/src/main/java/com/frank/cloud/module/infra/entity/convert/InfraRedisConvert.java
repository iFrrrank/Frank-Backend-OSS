package com.frank.cloud.module.infra.entity.convert;

import cn.hutool.core.util.StrUtil;
import com.frank.cloud.module.infra.entity.vo.InfraRedisMonitorRespVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.ArrayList;
import java.util.Properties;

@Mapper
public interface InfraRedisConvert {

    InfraRedisConvert INSTANCE = Mappers.getMapper(InfraRedisConvert.class);

    default InfraRedisMonitorRespVO build(Properties info, Long dbSize, Properties commandStats) {
        InfraRedisMonitorRespVO respVO = InfraRedisMonitorRespVO.builder().info(info).dbSize(dbSize).commandStats(new ArrayList<>(commandStats.size())).build();
        commandStats.forEach((key, value) -> {
            respVO.getCommandStats().add(InfraRedisMonitorRespVO.CommandStat.builder()
                    .command(StrUtil.subAfter((String) key, "cmdstat_", false))
                    .calls(Long.valueOf(StrUtil.subBetween((String) value, "calls=", ",")))
                    .usec(Long.valueOf(StrUtil.subBetween((String) value, "usec=", ",")))
                    .build());
        });
        return respVO;
    }
}
