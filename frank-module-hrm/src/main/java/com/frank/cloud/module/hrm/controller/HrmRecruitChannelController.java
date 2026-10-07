package com.frank.cloud.module.hrm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.hrm.entity.HrmRecruitChannelDO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitChannelDeleteReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitChannelPageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitChannelRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitChannelSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmRecruitChannelStatusReqVO;
import com.frank.cloud.module.hrm.service.HrmRecruitChannelService;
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
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;

@Tag(name = "管理后台 - HRM 招聘渠道")
@RestController
@RequestMapping("/hrm/recruit/channel")
@Validated
public class HrmRecruitChannelController {

    @Resource
    private HrmRecruitChannelService recruitChannelService;

    /**
     * 创建招聘渠道
     *
     * @param createReqVO 创建招聘渠道请求
     * @return 招聘渠道 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建招聘渠道")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:channel:create')")
    public CommonResult<Long> createRecruitChannel(@Valid @RequestBody HrmRecruitChannelSaveReqVO createReqVO) {
        return success(recruitChannelService.createRecruitChannel(createReqVO));
    }

    /**
     * 更新招聘渠道
     *
     * @param updateReqVO 更新招聘渠道请求
     * @return 更新是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新招聘渠道")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:channel:update')")
    public CommonResult<Boolean> updateRecruitChannel(@Valid @RequestBody HrmRecruitChannelSaveReqVO updateReqVO) {
        recruitChannelService.updateRecruitChannel(updateReqVO);
        return success(true);
    }

    /**
     * 更新招聘渠道状态
     *
     * @param statusReqVO 更新招聘渠道状态请求
     * @return 更新是否成功
     */
    @PutMapping("/update-status")
    @Operation(summary = "更新招聘渠道状态")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:channel:update')")
    public CommonResult<Boolean> updateRecruitChannelStatus(@Valid @RequestBody HrmRecruitChannelStatusReqVO statusReqVO) {
        recruitChannelService.updateRecruitChannelStatus(statusReqVO);
        return success(true);
    }

    /**
     * 删除招聘渠道
     *
     * @param deleteReqVO 删除招聘渠道请求
     * @return 删除是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除招聘渠道")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:channel:delete')")
    public CommonResult<Boolean> deleteRecruitChannel(@Valid @RequestBody HrmRecruitChannelDeleteReqVO deleteReqVO) {
        recruitChannelService.deleteRecruitChannel(deleteReqVO);
        return success(true);
    }

    /**
     * 获取招聘渠道
     *
     * @param id 招聘渠道 Id
     * @return 招聘渠道详情
     */
    @GetMapping("/get")
    @Operation(summary = "获取招聘渠道")
    @Parameter(name = "id", description = "招聘渠道 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:channel:query')")
    public CommonResult<HrmRecruitChannelRespVO> getRecruitChannel(@RequestParam("id") Long id) {
        HrmRecruitChannelDO recruitChannel = recruitChannelService.getRecruitChannel(id);
        return success(BeanUtils.toBean(recruitChannel, HrmRecruitChannelRespVO.class));
    }

    /**
     * 获取招聘渠道分页列表
     *
     * @param pageReqVO 招聘渠道分页请求
     * @return 招聘渠道分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取招聘渠道分页列表")
    @PreAuthorize("@ss.hasPermission('hrm:recruit:channel:query')")
    public CommonResult<PageResult<HrmRecruitChannelRespVO>> getRecruitChannelPage(@Validated HrmRecruitChannelPageReqVO pageReqVO) {
        PageResult<HrmRecruitChannelDO> pageResult = recruitChannelService.getRecruitChannelPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, HrmRecruitChannelRespVO.class));
    }

    /**
     * 获取招聘渠道精简列表
     *
     * @return 招聘渠道精简列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取招聘渠道精简列表", description = "用于招聘职位、候选人等表单的下拉选项")
    public CommonResult<List<HrmRecruitChannelRespVO>> getRecruitChannelSimpleList() {
        return success(convertList(recruitChannelService.getRecruitChannelSimpleList(), channel ->
                new HrmRecruitChannelRespVO().setId(channel.getId()).setName(channel.getName()).setStatus(channel.getStatus())));
    }
}
