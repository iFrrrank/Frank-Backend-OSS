package com.frank.cloud.module.system.controller;

import cn.hutool.core.lang.Assert;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.ip.Area;
import com.frank.cloud.framework.ip.utils.AreaUtils;
import com.frank.cloud.framework.ip.utils.IPUtils;
import com.frank.cloud.module.system.entity.vo.SystemAreaNodeRespVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/system/area")
@Validated
public class SystemAreaController {

    /**
     * 获取地区树
     *
     * @return 地区节点列表
     */
    @GetMapping("/tree")
    @Operation(summary = "获取地区树")
    public CommonResult<List<SystemAreaNodeRespVO>> getAreaTree() {
        Area area = AreaUtils.getArea(Area.ID_CHINA);
        Assert.notNull(area, "获取不到中国");
        return success(BeanUtils.toBean(area.getChildren(), SystemAreaNodeRespVO.class));
    }

    /**
     * 获取 IP 对应的地区名
     *
     * @param ip IP 地址
     * @return 地区名
     */
    @GetMapping("/get-by-ip")
    @Operation(summary = "获取 IP 对应的地区名")
    @Parameter(name = "ip", description = "IP 地址", required = true)
    public CommonResult<String> getAreaByIp(@RequestParam("ip") String ip) {
        // 获取城市
        Area area = IPUtils.getArea(ip);
        if (area == null) {
            return success("未知");
        }
        // 格式化返回
        return success(AreaUtils.format(area.getId()));
    }
}
