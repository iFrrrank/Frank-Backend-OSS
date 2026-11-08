package com.frank.cloud.module.fms.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.fms.entity.FmsAccountUserDO;
import com.frank.cloud.module.fms.entity.vo.FmsAccountUserRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsAccountUserUpdateReqVO;
import com.frank.cloud.module.fms.service.FmsAccountUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.MapUtils.findAndThen;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - FMS 账套用户")
@RestController
@RequestMapping("/fms/config/account-user")
@Validated
public class FmsAccountUserController {

    @Resource
    private FmsAccountUserService accountUserService;

    @Resource
    private AdminUserApi adminUserApi;

    @Resource
    private DeptApi deptApi;

    /**
     * 获取账套用户列表
     *
     * @param accountSetId 账套 Id
     * @return 账套用户列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取账套用户列表")
    @Parameter(name = "accountSetId", description = "账套 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fms:config:account-set:authorize')")
    public CommonResult<List<FmsAccountUserRespVO>> getAccountUserList(@RequestParam("accountSetId") Long accountSetId) {
        List<FmsAccountUserDO> accountUsers = accountUserService.getAccountUserList(accountSetId, getLoginUserId());
        return success(buildAccountUserRespVOList(accountUsers));
    }

    /**
     * 更新账套用户列表
     *
     * @param updateReqVO 更新账套用户请求
     * @return 更新是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新账套用户列表")
    @PreAuthorize("@ss.hasPermission('fms:config:account-set:authorize')")
    public CommonResult<Boolean> updateAccountUserList(@Valid @RequestBody FmsAccountUserUpdateReqVO updateReqVO) {
        accountUserService.updateAccountUserList(updateReqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 更新默认账套状态
     *
     * @param accountSetId 账套 Id
     * @return 更新是否成功
     */
    @PutMapping("/update-default-status")
    @Operation(summary = "更新默认账套状态")
    @PreAuthorize("@ss.hasPermission('fms:config:account-set:query')")
    public CommonResult<Boolean> updateAccountSetDefaultStatus(@RequestParam("accountSetId") Long accountSetId) {
        accountUserService.updateAccountSetDefaultStatus(accountSetId, getLoginUserId());
        return success(true);
    }

    /**
     * 构建账套用户响应对象
     *
     * @param accountUsers accountUsers
     * @return 结果
     */
    private List<FmsAccountUserRespVO> buildAccountUserRespVOList(List<FmsAccountUserDO> accountUsers) {
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(convertSet(accountUsers, FmsAccountUserDO::getUserId));
        Map<Long, DeptRespDTO> deptMap = deptApi.getDeptMap(convertSet(userMap.values(), AdminUserRespDTO::getDeptId));
        return convertList(accountUsers, accountUser -> {
            FmsAccountUserRespVO respVO = BeanUtils.toBean(accountUser, FmsAccountUserRespVO.class);
            findAndThen(userMap, accountUser.getUserId(), user -> {
                respVO.setNickname(user.getNickname()).setMobile(user.getMobile()).setEmail(user.getEmail()).setStatus(user.getStatus());
                findAndThen(deptMap, user.getDeptId(), dept -> respVO.setDeptName(dept.getName()));
            });
            return respVO;
        });
    }
}
