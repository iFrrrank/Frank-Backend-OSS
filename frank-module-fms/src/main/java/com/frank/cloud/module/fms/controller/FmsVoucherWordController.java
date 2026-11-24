package com.frank.cloud.module.fms.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.fms.entity.FmsVoucherWordDO;
import com.frank.cloud.module.fms.entity.vo.FmsVoucherWordRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsVoucherWordSaveReqVO;
import com.frank.cloud.module.fms.service.FmsVoucherWordService;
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

@Tag(name = "管理后台 - FMS 凭证字")
@RestController
@RequestMapping("/fms/config/voucher-word")
@Validated
public class FmsVoucherWordController {

    @Resource
    private FmsVoucherWordService voucherWordService;

    /**
     * 创建凭证字
     *
     * @param createReqVO 创建凭证字请求
     * @return 凭证字 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建凭证字")
    @PreAuthorize("@ss.hasPermission('fms:config:voucher-word:create')")
    public CommonResult<Long> createVoucherWord(@Valid @RequestBody FmsVoucherWordSaveReqVO createReqVO) {
        return success(voucherWordService.createVoucherWord(createReqVO, getLoginUserId()));
    }

    /**
     * 修改凭证字
     *
     * @param updateReqVO 更新凭证字请求
     * @return 修改是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "修改凭证字")
    @PreAuthorize("@ss.hasPermission('fms:config:voucher-word:update')")
    public CommonResult<Boolean> updateVoucherWord(@Valid @RequestBody FmsVoucherWordSaveReqVO updateReqVO) {
        voucherWordService.updateVoucherWord(updateReqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 删除凭证字
     *
     * @param accountSetId 账套 Id
     * @param id           凭证字 Id
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除凭证字")
    @Parameter(name = "id", description = "凭证字 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fms:config:voucher-word:delete')")
    public CommonResult<Boolean> deleteVoucherWord(
            @RequestParam("accountSetId") @NotNull Long accountSetId,
            @RequestParam("id") @NotNull Long id) {
        voucherWordService.deleteVoucherWord(accountSetId, id, getLoginUserId());
        return success(true);
    }

    /**
     * 获取凭证字管理列表
     *
     * @param accountSetId 账套 Id
     * @return 凭证字列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取凭证字管理列表")
    @Parameter(name = "accountSetId", description = "账套 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('fms:config:voucher-word:query')")
    public CommonResult<List<FmsVoucherWordRespVO>> getVoucherWordList(@RequestParam("accountSetId") @NotNull Long accountSetId) {
        List<FmsVoucherWordDO> list = voucherWordService.getVoucherWordList(accountSetId, getLoginUserId());
        return success(BeanUtils.toBean(list, FmsVoucherWordRespVO.class));
    }

    /**
     * 获取凭证字精简列表
     *
     * @param accountSetId 账套 Id
     * @return 凭证字列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取凭证字精简列表")
    @Parameter(name = "accountSetId", description = "账套 Id", required = true, example = "1024")
    public CommonResult<List<FmsVoucherWordRespVO>> getVoucherWordSimpleList(@RequestParam("accountSetId") @NotNull Long accountSetId) {
        return success(convertList(voucherWordService.getVoucherWordList(accountSetId, getLoginUserId()), voucherWord -> new FmsVoucherWordRespVO().setId(voucherWord.getId())
                .setName(voucherWord.getName()).setDefaultStatus(voucherWord.getDefaultStatus())));
    }
}
