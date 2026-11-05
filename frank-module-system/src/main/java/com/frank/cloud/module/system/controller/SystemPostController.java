package com.frank.cloud.module.system.controller;

import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.common.enums.CommonStatusEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageParam;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.system.entity.SystemPostDO;
import com.frank.cloud.module.system.entity.vo.SystemPostPageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemPostRespVO;
import com.frank.cloud.module.system.entity.vo.SystemPostSaveReqVO;
import com.frank.cloud.module.system.entity.vo.SystemPostSimpleRespVO;
import com.frank.cloud.module.system.service.SystemPostService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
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
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import static com.frank.cloud.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/system/post")
@Validated
public class SystemPostController {

    @Resource
    private SystemPostService postService;

    /**
     * 创建岗位
     *
     * @param createReqVO 创建岗位请求
     * @return 岗位 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建岗位")
    @PreAuthorize("@ss.hasPermission('system:post:create')")
    public CommonResult<Long> createPost(@Valid @RequestBody SystemPostSaveReqVO createReqVO) {
        Long postId = postService.createPost(createReqVO);
        return success(postId);
    }

    /**
     * 修改岗位
     *
     * @param updateReqVO 修改岗位请求
     * @return 修改岗位是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "修改岗位")
    @PreAuthorize("@ss.hasPermission('system:post:update')")
    public CommonResult<Boolean> updatePost(@Valid @RequestBody SystemPostSaveReqVO updateReqVO) {
        postService.updatePost(updateReqVO);
        return success(true);
    }

    /**
     * 删除岗位
     *
     * @param id 岗位 Id
     * @return 删除岗位是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除岗位")
    @PreAuthorize("@ss.hasPermission('system:post:delete')")
    public CommonResult<Boolean> deletePost(@RequestParam("id") Long id) {
        postService.deletePost(id);
        return success(true);
    }

    /**
     * 批量删除岗位
     *
     * @param ids 岗位 Id 列表
     * @return 批量删除是否成功
     */
    @DeleteMapping("/delete-list")
    @Operation(summary = "批量删除岗位")
    @Parameter(name = "ids", description = "岗位 Id 列表", required = true)
    @PreAuthorize("@ss.hasPermission('system:post:delete')")
    public CommonResult<Boolean> deletePostList(@RequestParam("ids") List<Long> ids) {
        postService.deletePostList(ids);
        return success(true);
    }

    /**
     * 获取岗位信息
     *
     * @param id 岗位 Id
     * @return 岗位信息
     */
    @GetMapping(value = "/get")
    @Operation(summary = "获取岗位信息")
    @Parameter(name = "id", description = "岗位 Id", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('system:post:query')")
    public CommonResult<SystemPostRespVO> getPost(@RequestParam("id") Long id) {
        SystemPostDO post = postService.getPost(id);
        return success(BeanUtils.toBean(post, SystemPostRespVO.class));
    }

    /**
     * 获取岗位列表
     *
     * @return 岗位列表
     */
    @GetMapping(value = {"/list-all-simple", "simple-list"})
    @Operation(summary = "获取岗位列表", description = "只包含被开启的岗位，主要用于前端的下拉选项")
    public CommonResult<List<SystemPostSimpleRespVO>> getSimplePostList() {
        // 获取岗位列表，只要开启状态的
        List<SystemPostDO> list = postService.getPostList(null, Collections.singleton(CommonStatusEnum.ENABLE.getStatus()));
        // 排序后，返回给前端
        list.sort(Comparator.comparing(SystemPostDO::getSort));
        return success(BeanUtils.toBean(list, SystemPostSimpleRespVO.class));
    }

    /**
     * 获取岗位分页列表
     *
     * @param pageReqVO 获取岗位分页列表请求
     * @return 岗位分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取岗位分页列表")
    @PreAuthorize("@ss.hasPermission('system:post:query')")
    public CommonResult<PageResult<SystemPostRespVO>> getPostPage(@Validated SystemPostPageReqVO pageReqVO) {
        PageResult<SystemPostDO> pageResult = postService.getPostPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SystemPostRespVO.class));
    }

    /**
     * 导出岗位
     *
     * @param response HttpServletResponse
     * @param reqVO    岗位分页列表请求
     * @throws IOException IOException
     */
    @GetMapping({"/export", "/export-excel"})
    @Operation(summary = "导出岗位")
    @PreAuthorize("@ss.hasPermission('system:post:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void export(HttpServletResponse response, @Validated SystemPostPageReqVO reqVO) throws IOException {
        reqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SystemPostDO> list = postService.getPostPage(reqVO).getList();
        // 输出
        ExcelUtils.write(response, "岗位数据.xls", "岗位列表", SystemPostRespVO.class, BeanUtils.toBean(list, SystemPostRespVO.class));
    }
}
