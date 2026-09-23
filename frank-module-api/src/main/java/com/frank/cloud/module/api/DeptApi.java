package com.frank.cloud.module.api;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.constants.RpcConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Collection;
import java.util.List;
import java.util.Map;

@FeignClient(name = RpcConstants.SYSTEM_SERVER_NAME, contextId = "DeptApi")
@Tag(name = "RPC 服务 - 部门")
public interface DeptApi {

    String PREFIX = RpcConstants.SYSTEM_SERVER_PREFIX + "/dept";

    @GetMapping(PREFIX + "/get")
    @Operation(summary = "获取部门信息")
    @Parameter(name = "id", description = "部门 Id", example = "1024", required = true)
    CommonResult<DeptRespDTO> getDept(@RequestParam("id") Long id);

    @GetMapping(PREFIX + "/list")
    @Operation(summary = "获取部门列表")
    @Parameter(name = "ids", description = "部门 Ids", example = "1,2", required = true)
    CommonResult<List<DeptRespDTO>> getDeptList(@RequestParam("ids") Collection<Long> ids);

    @GetMapping(PREFIX + "/valid")
    @Operation(summary = "校验部门是否合法")
    @Parameter(name = "ids", description = "部门 Ids", example = "1,2", required = true)
    CommonResult<Boolean> validateDeptList(@RequestParam("ids") Collection<Long> ids);

    /**
     * 获取指定 Ids 的部门 Map
     *
     * @param ids 部门 Ids
     * @return 部门 Map
     */
    default Map<Long, DeptRespDTO> getDeptMap(Collection<Long> ids) {
        List<DeptRespDTO> list = getDeptList(ids).getCheckedData();
        return CollectionUtils.convertMap(list, DeptRespDTO::getId);
    }

    @GetMapping(PREFIX + "/list-child")
    @Operation(summary = "获取指定部门的所有子部门")
    @Parameter(name = "id", description = "部门 Id", example = "1024", required = true)
    CommonResult<List<DeptRespDTO>> getChildDeptList(@RequestParam("id") Long id);

    @GetMapping(PREFIX + "/list-child-by-ids")
    @Operation(summary = "获取指定部门的所有子部门")
    @Parameter(name = "ids", description = "部门 Ids", example = "1, 2", required = true)
    CommonResult<List<DeptRespDTO>> getChildDeptList(@RequestParam("ids") Collection<Long> ids);

    @GetMapping(PREFIX + "/list-parent")
    @Operation(summary = "获取指定部门的所有父部门")
    @Parameter(name = "id", description = "部门 Id", example = "1024", required = true)
    CommonResult<List<DeptRespDTO>> getParentDeptList(@RequestParam("id") Long id);
}
