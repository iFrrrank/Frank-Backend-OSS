package com.frank.cloud.module.fms.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.fms.entity.FmsAccountSetDO;
import com.frank.cloud.module.fms.entity.FmsAccountUserDO;
import com.frank.cloud.module.fms.entity.vo.FmsAccountSetInitializeReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsAccountSetRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsAccountSetSaveReqVO;
import com.frank.cloud.module.fms.service.FmsAccountSetService;
import com.frank.cloud.module.fms.service.FmsAccountUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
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
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - FMS 账套")
@RestController
@RequestMapping("/fms/config/account-set")
@Validated
public class FmsAccountSetController {

    @Resource
    private FmsAccountSetService accountSetService;

    @Resource
    private FmsAccountUserService accountUserService;

    /**
     * 创建账套
     *
     * @param createReqVO 创建账套请求
     * @return 账套 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建账套")
    @PreAuthorize("@ss.hasPermission('fms:config:account-set:create')")
    public CommonResult<Long> createAccountSet(@Valid @RequestBody FmsAccountSetSaveReqVO createReqVO) {
        return success(accountSetService.createAccountSet(createReqVO, getLoginUserId()));
    }

    /**
     * 更新账套
     *
     * @param updateReqVO 更新账套请求
     * @return 更新账套是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新账套")
    @PreAuthorize("@ss.hasPermission('fms:config:account-set:update')")
    public CommonResult<Boolean> updateAccountSet(@Valid @RequestBody FmsAccountSetSaveReqVO updateReqVO) {
        accountSetService.updateAccountSet(updateReqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 初始化账套
     *
     * @param initializeReqVO 初始化账套请求
     * @return 初始化是否成功
     */
    @PutMapping("/initialize")
    @Operation(summary = "初始化账套")
    @PreAuthorize("@ss.hasPermission('fms:config:account-set:initialize')")
    public CommonResult<Boolean> initializeAccountSet(@Valid @RequestBody FmsAccountSetInitializeReqVO initializeReqVO) {
        accountSetService.initializeAccountSet(initializeReqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 获取账套
     *
     * @param id 账套 Id
     * @return 账套详情
     */
    @GetMapping("/get")
    @Operation(summary = "获取账套")
    @Parameter(name = "id", description = "账套 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fms:config:account-set:query')")
    public CommonResult<FmsAccountSetRespVO> getAccountSet(@RequestParam("id") Long id) {
        FmsAccountSetDO accountSet = accountSetService.validateAccountSetReadPermission(id, getLoginUserId());
        FmsAccountUserDO accountUser = accountUserService.getAccountUser(id, getLoginUserId());
        return success(buildAccountSetRespVO(accountSet, accountUser));
    }

    /**
     * 获取当前用户账套列表
     *
     * @return 账套列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取当前用户账套列表")
    @PreAuthorize("@ss.hasPermission('fms:config:account-set:query')")
    public CommonResult<List<FmsAccountSetRespVO>> getAccountSetList() {
        List<FmsAccountUserDO> accountUsers = accountUserService.getAccountUserList(getLoginUserId());
        Map<Long, FmsAccountSetDO> accountSetMap = accountSetService.getAccountSetMap(convertSet(accountUsers, FmsAccountUserDO::getAccountSetId));
        return success(buildAccountSetRespVOList(accountSetMap, accountUsers));
    }

    /**
     * 构建账套响应对象
     *
     * @param accountSet  账套集合
     * @param accountUser 账套用户
     * @return 账套响应对象
     */
    private FmsAccountSetRespVO buildAccountSetRespVO(FmsAccountSetDO accountSet, FmsAccountUserDO accountUser) {
        return BeanUtils.toBean(accountSet, FmsAccountSetRespVO.class)
                .setDefaultStatus(accountUser.getDefaultStatus()).setFounder(accountUser.getFounder())
                .setLevel(accountUser.getLevel());
    }

    /**
     * 构建账套响应对象
     *
     * @param accountSetMap 账套 Map
     * @param accountUsers  账套用户集合
     * @return 账套响应对象
     */
    private List<FmsAccountSetRespVO> buildAccountSetRespVOList(Map<Long, FmsAccountSetDO> accountSetMap, List<FmsAccountUserDO> accountUsers) {
        return convertList(accountUsers, accountUser -> buildAccountSetRespVO(
                accountSetMap.get(accountUser.getAccountSetId()), accountUser));
    }
}
