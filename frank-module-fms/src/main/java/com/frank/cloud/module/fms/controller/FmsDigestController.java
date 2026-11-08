package com.frank.cloud.module.fms.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.fms.entity.FmsDigestDO;
import com.frank.cloud.module.fms.entity.vo.FmsDigestRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsDigestSaveReqVO;
import com.frank.cloud.module.fms.service.FmsDigestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;


@Tag(name = "管理后台 - FMS 常用摘要")
@RestController
@RequestMapping("/fms/config/digest")
@Validated
public class FmsDigestController {

    @Resource
    private FmsDigestService digestService;

    /**
     * 创建常用摘要
     *
     * @param createReqVO 创建常用摘要请求
     * @return 常用摘要 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建常用摘要")
    @PreAuthorize("@ss.hasPermission('fms:config:digest:create')")
    public CommonResult<Long> createDigest(@Valid @RequestBody FmsDigestSaveReqVO createReqVO) {
        return success(digestService.createDigest(createReqVO, getLoginUserId()));
    }

    /**
     * 修改常用摘要
     *
     * @param updateReqVO 更新常用摘要请求
     * @return 修改是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "修改常用摘要")
    @PreAuthorize("@ss.hasPermission('fms:config:digest:update')")
    public CommonResult<Boolean> updateDigest(@Valid @RequestBody FmsDigestSaveReqVO updateReqVO) {
        digestService.updateDigest(updateReqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 删除常用摘要
     *
     * @param accountSetId 账套 Id
     * @param id           常用摘要Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除常用摘要")
    @Parameter(name = "id", description = "常用摘要Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fms:config:digest:delete')")
    public CommonResult<Boolean> deleteDigest(@RequestParam("accountSetId") @NotNull Long accountSetId, @RequestParam("id") @NotNull Long id) {
        digestService.deleteDigest(accountSetId, id, getLoginUserId());
        return success(true);
    }

    /**
     * 获取常用摘要管理列表
     *
     * @param accountSetId 账套 Id
     * @return 常用摘要列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取常用摘要管理列表")
    @Parameter(name = "accountSetId", description = "账套 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fms:config:digest:query')")
    public CommonResult<List<FmsDigestRespVO>> getDigestList(@RequestParam("accountSetId") @NotNull Long accountSetId) {
        List<FmsDigestDO> list = digestService.getDigestList(accountSetId, getLoginUserId());
        return success(BeanUtils.toBean(list, FmsDigestRespVO.class));
    }

    /**
     * 获取常用摘要精简列表
     *
     * @param accountSetId 账套 Id
     * @return 常用摘要列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取常用摘要精简列表")
    @Parameter(name = "accountSetId", description = "账套 Id", required = true, example = "1024")
    public CommonResult<List<FmsDigestRespVO>> getDigestSimpleList(@RequestParam("accountSetId") @NotNull Long accountSetId) {
        List<FmsDigestDO> list = digestService.getDigestList(accountSetId, getLoginUserId());
        return success(convertList(list, digest -> new FmsDigestRespVO()
                .setId(digest.getId()).setAccountSetId(digest.getAccountSetId()).setContent(digest.getContent())));
    }
}
