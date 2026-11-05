package com.frank.cloud.module.api;

import cn.hutool.core.convert.Convert;
import com.fhs.core.trans.anno.AutoTrans;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.service.AutoTransable;
import com.frank.cloud.framework.common.util.collection.CollectionUtils;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.constants.RpcConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@FeignClient(name = RpcConstants.SYSTEM_SERVER_NAME, contextId = "AdminUserApi")
@Tag(name = "RPC 服务 - 管理员用户")
@AutoTrans(namespace = AdminUserApi.PREFIX, fields = {"nickname"})
public interface AdminUserApi extends AutoTransable<AdminUserRespDTO> {

    String PREFIX = RpcConstants.SYSTEM_SERVER_PREFIX + "/user";

    @GetMapping(PREFIX + "/get")
    @Operation(summary = "通过用户 Id 查询用户")
    @Parameter(name = "id", description = "用户 Id", example = "1", required = true)
    CommonResult<AdminUserRespDTO> getUser(@RequestParam("id") Long id);

    @GetMapping(PREFIX + "/get-by-mobile")
    @Operation(summary = "通过手机号查询用户")
    CommonResult<AdminUserRespDTO> getUserByMobile(@RequestParam("mobile") String mobile);

    @GetMapping(PREFIX + "/list-by-subordinate")
    @Operation(summary = "通过用户 Id 查询用户下属")
    @Parameter(name = "id", description = "用户 Id", example = "1", required = true)
    CommonResult<List<AdminUserRespDTO>> getUserListBySubordinate(@RequestParam("id") Long id);

    @GetMapping(PREFIX + "/list")
    @Operation(summary = "通过用户 Ids 查询用户们")
    @Parameter(name = "ids", description = "用户 Ids", example = "1,2", required = true)
    CommonResult<List<AdminUserRespDTO>> getUserList(@RequestParam("ids") Collection<Long> ids);

    @GetMapping(PREFIX + "/list-by-dept-id")
    @Operation(summary = "获取指定部门的用户列表")
    @Parameter(name = "deptIds", description = "部门 Ids", example = "1,2", required = true)
    CommonResult<List<AdminUserRespDTO>> getUserListByDeptIds(@RequestParam("deptIds") Collection<Long> deptIds);

    @GetMapping(PREFIX + "/list-by-post-id")
    @Operation(summary = "获取指定岗位的用户列表")
    @Parameter(name = "postIds", description = "岗位 Ids", example = "2,3", required = true)
    CommonResult<List<AdminUserRespDTO>> getUserListByPostIds(@RequestParam("postIds") Collection<Long> postIds);

    @GetMapping(PREFIX + "/list-by-nickname")
    @Operation(summary = "根据昵称模糊搜索用户")
    @Parameter(name = "nickname", description = "昵称关键词", example = "Frank", required = true)
    CommonResult<List<AdminUserRespDTO>> getUserListByNickname(@RequestParam("nickname") String nickname);

    @GetMapping(PREFIX + "/list-by-status")
    @Operation(summary = "获取指定状态的用户列表")
    @Parameter(name = "status", description = "用户状态", required = true, example = "0")
    CommonResult<List<AdminUserRespDTO>> getUserListByStatus(@RequestParam("status") Integer status);

    /**
     * 获取用户 Map
     *
     * @param ids 用户 Ids
     * @return 用户 Map
     */
    default Map<Long, AdminUserRespDTO> getUserMap(Collection<Long> ids) {
        List<AdminUserRespDTO> users = getUserList(ids).getCheckedData();
        return CollectionUtils.convertMap(users, AdminUserRespDTO::getId);
    }

    /**
     * 校验用户是否有效。如下情况，视为无效：
     * 1. 用户 Id 不存在
     * 2. 用户被禁用
     *
     * @param id 用户 Id
     * @return 校验通过的用户信息
     */
    default AdminUserRespDTO validateUser(Long id) {
        validateUserList(Collections.singleton(id)).checkError();
        return getUser(id).getCheckedData();
    }

    @GetMapping(PREFIX + "/valid")
    @Operation(summary = "校验用户们是否有效")
    @Parameter(name = "ids", description = "用户 Ids", example = "3,5", required = true)
    CommonResult<Boolean> validateUserList(@RequestParam("ids") Collection<Long> ids);

    @Override
    @GetMapping("select")
    default List<AdminUserRespDTO> selectByIds(List<?> ids) {
        return getUserList(Convert.toList(Long.class, ids)).getCheckedData();
    }

    @Override
    @GetMapping("select-list")
    default AdminUserRespDTO selectById(Object id) {
        return getUser(Convert.toLong(id)).getCheckedData();
    }
}
