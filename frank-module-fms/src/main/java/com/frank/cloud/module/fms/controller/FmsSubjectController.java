package com.frank.cloud.module.fms.controller;

import cn.hutool.core.collection.CollUtil;
import com.frank.cloud.framework.apilog.core.annotation.ApiAccessLog;
import com.frank.cloud.framework.apilog.core.enums.OperateTypeEnum;
import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.framework.excel.core.util.ExcelUtils;
import com.frank.cloud.module.fms.entity.FmsAuxiliaryTypeDO;
import com.frank.cloud.module.fms.entity.FmsSubjectDO;
import com.frank.cloud.module.fms.entity.vo.FmsSubjectDeleteReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsSubjectImportExcelVO;
import com.frank.cloud.module.fms.entity.vo.FmsSubjectImportRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsSubjectListReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsSubjectRespVO;
import com.frank.cloud.module.fms.entity.vo.FmsSubjectSaveReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsSubjectStatusReqVO;
import com.frank.cloud.module.fms.entity.vo.FmsSubjectUsageRespVO;
import com.frank.cloud.module.fms.service.FmsAuxiliaryTypeService;
import com.frank.cloud.module.fms.service.FmsSubjectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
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
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSetByFlatMap;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - FMS 会计科目")
@RestController
@RequestMapping("/fms/config/subject")
@Validated
public class FmsSubjectController {

    @Resource
    private FmsSubjectService subjectService;

    @Resource
    private FmsAuxiliaryTypeService auxiliaryTypeService;

    /**
     * 创建科目
     *
     * @param createReqVO 创建会计科目请求
     * @return 会计科目 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建科目")
    @PreAuthorize("@ss.hasPermission('fms:config:subject:create')")
    public CommonResult<Long> createSubject(@Valid @RequestBody FmsSubjectSaveReqVO createReqVO) {
        return success(subjectService.createSubject(createReqVO, getLoginUserId()));
    }

    /**
     * 更新科目
     *
     * @param updateReqVO 更新会计科目请求
     * @return 更新是否成功
     */
    @PutMapping("/update")
    @Operation(summary = "更新科目")
    @PreAuthorize("@ss.hasPermission('fms:config:subject:update')")
    public CommonResult<Boolean> updateSubject(@Valid @RequestBody FmsSubjectSaveReqVO updateReqVO) {
        subjectService.updateSubject(updateReqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 删除科目
     *
     * @param deleteReqVO 删除会计科目请求
     * @return 删除是否成功
     */
    @DeleteMapping("/delete-list")
    @Operation(summary = "删除科目")
    @PreAuthorize("@ss.hasPermission('fms:config:subject:delete')")
    public CommonResult<Boolean> deleteSubjectList(@Valid @RequestBody FmsSubjectDeleteReqVO deleteReqVO) {
        subjectService.deleteSubjectList(deleteReqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 更新科目状态
     *
     * @param statusReqVO 更新会计科目状态请求
     * @return 更新是否成功
     */
    @PutMapping("/update-status")
    @Operation(summary = "更新科目状态")
    @PreAuthorize("@ss.hasPermission('fms:config:subject:update')")
    public CommonResult<Boolean> updateSubjectStatus(@Valid @RequestBody FmsSubjectStatusReqVO statusReqVO) {
        subjectService.updateSubjectStatus(statusReqVO, getLoginUserId());
        return success(true);
    }

    /**
     * 获取科目
     *
     * @param accountSetId 账套 Id
     * @param id           科目 Id
     * @return 会计科目详情
     */
    @GetMapping("/get")
    @Operation(summary = "获取科目")
    @Parameters({
            @Parameter(name = "accountSetId", description = "账套 Id", required = true, example = "1024"),
            @Parameter(name = "id", description = "科目 Id", required = true, example = "1024")
    })
    @PreAuthorize("@ss.hasPermission('fms:config:subject:query')")
    public CommonResult<FmsSubjectRespVO> getSubject(
            @RequestParam("accountSetId") @NotNull Long accountSetId,
            @RequestParam("id") @NotNull Long id) {
        FmsSubjectDO subject = subjectService.getSubject(accountSetId, id, getLoginUserId());
        return success(buildSubjectRespVO(subject));
    }

    /**
     * 获取科目使用情况
     *
     * @param accountSetId 账套 Id
     * @param id           科目 Id
     * @return 会计科目详情
     */
    @GetMapping("/get-usage")
    @Operation(summary = "获取科目使用情况")
    @Parameters({
            @Parameter(name = "accountSetId", description = "账套 Id", required = true, example = "1024"),
            @Parameter(name = "id", description = "科目 Id", required = true, example = "1024")
    })
    @PreAuthorize("@ss.hasPermission('fms:config:subject:query')")
    public CommonResult<FmsSubjectUsageRespVO> getSubjectUsage(
            @RequestParam("accountSetId") @NotNull Long accountSetId,
            @RequestParam("id") @NotNull Long id) {
        return success(subjectService.getSubjectUsage(accountSetId, id, getLoginUserId()));
    }

    /**
     * 获取科目列表
     *
     * @param listReqVO 查询会计科目请求
     * @return 会计科目列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取科目列表")
    @PreAuthorize("@ss.hasPermission('fms:config:subject:query')")
    public CommonResult<List<FmsSubjectRespVO>> getSubjectList(@Valid FmsSubjectListReqVO listReqVO) {
        List<FmsSubjectDO> subjects = subjectService.getSubjectList(listReqVO, getLoginUserId());
        return success(buildSubjectRespVOList(subjects));
    }

    /**
     * 获取科目精简列表
     *
     * @param listReqVO 查询会计科目请求
     * @return 会计科目列表
     */
    @GetMapping("/simple-list")
    @Operation(summary = "获取科目精简列表")
    public CommonResult<List<FmsSubjectRespVO>> getSubjectSimpleList(@Valid FmsSubjectListReqVO listReqVO) {
        List<FmsSubjectDO> subjects = subjectService.getSubjectList(listReqVO, getLoginUserId());
        return success(convertList(subjects, subject -> new FmsSubjectRespVO()
                .setId(subject.getId()).setParentId(subject.getParentId())
                .setCode(subject.getCode()).setName(subject.getName()).setType(subject.getType())
                .setBalanceDirection(subject.getBalanceDirection()).setStatus(subject.getStatus())
                .setLevel(subject.getLevel()).setAuxiliaryTypeIds(subject.getAuxiliaryTypeIds())
                .setQuantityAccounting(subject.getQuantityAccounting()).setQuantityUnit(subject.getQuantityUnit())));
    }

    /**
     * 导出科目
     *
     * @param listReqVO 查询会计科目请求
     * @param response  响应
     * @throws IOException IO 异常
     */
    @GetMapping("/export-excel")
    @Operation(summary = "导出科目")
    @PreAuthorize("@ss.hasPermission('fms:config:subject:export')")
    @ApiAccessLog(operateType = OperateTypeEnum.EXPORT)
    public void exportSubject(@Valid FmsSubjectListReqVO listReqVO, HttpServletResponse response) throws IOException {
        List<FmsSubjectDO> subjects = subjectService.getSubjectList(listReqVO, getLoginUserId());
        ExcelUtils.write(response, "科目设置.xlsx", "科目设置", FmsSubjectRespVO.class, buildSubjectRespVOList(subjects));
    }

    /**
     * 获取科目导入模板
     *
     * @param response 响应
     * @throws IOException IO 异常
     */
    @GetMapping("/get-import-template")
    @Operation(summary = "获取科目导入模板")
    @PreAuthorize("@ss.hasPermission('fms:config:subject:import')")
    @ApiAccessLog(operateType = OperateTypeEnum.EXPORT)
    public void getSubjectImportTemplate(HttpServletResponse response) throws IOException {
        List<FmsSubjectImportExcelVO> list = Arrays.asList(
                FmsSubjectImportExcelVO.builder().code("1001").name("库存现金").parentSubjectCode("0").balanceDirection("借").categoryName("流动资产").build(),
                FmsSubjectImportExcelVO.builder().code("100101").name("人民币现金")
                        .parentSubjectCode("1001").balanceDirection("借").categoryName("流动资产")
                        .auxiliaryNames("部门/职员").build());
        ExcelUtils.write(response, "科目导入模板.xlsx", "科目列表", FmsSubjectImportExcelVO.class, list);
    }

    /**
     * 导入科目
     *
     * @param accountSetId 账套 Id
     * @param file         Excel 文件
     * @return 会计科目详情
     * @throws IOException IO 异常
     */
    @PostMapping("/import")
    @Operation(summary = "导入科目")
    @Parameters({
            @Parameter(name = "accountSetId", description = "账套 Id", required = true, example = "1024"),
            @Parameter(name = "file", description = "Excel 文件", required = true)
    })
    @PreAuthorize("@ss.hasPermission('fms:config:subject:import')")
    @ApiAccessLog(operateType = OperateTypeEnum.IMPORT)
    public CommonResult<FmsSubjectImportRespVO> importSubject(
            @RequestParam("accountSetId") @NotNull Long accountSetId,
            @RequestParam("file") MultipartFile file) throws IOException {
        List<FmsSubjectImportExcelVO> importSubjects = ExcelUtils.read(file, FmsSubjectImportExcelVO.class);
        return success(subjectService.importSubjectList(accountSetId, importSubjects, getLoginUserId()));
    }

    /**
     * 构建会计科目响应对象
     *
     * @param subjects subjects
     * @return 结果
     */
    private List<FmsSubjectRespVO> buildSubjectRespVOList(List<FmsSubjectDO> subjects) {
        Map<Long, FmsAuxiliaryTypeDO> auxiliaryTypeMap = auxiliaryTypeService.getAuxiliaryTypeMap(convertSetByFlatMap(subjects, FmsSubjectDO::getAuxiliaryTypeIds, List::stream));
        return convertList(subjects, subject -> {
            FmsSubjectRespVO subjectVO = BeanUtils.toBean(subject, FmsSubjectRespVO.class).setCategoryDictValue(subject.getType() + "-" + subject.getCategory());
            subjectVO.setAuxiliaryTypeNames(convertList(subject.getAuxiliaryTypeIds(), auxiliaryTypeId -> auxiliaryTypeMap.get(auxiliaryTypeId).getName()));
            if (Boolean.FALSE.equals(subject.getQuantityAccounting())) {
                subjectVO.setQuantityUnit("");
            }
            return subjectVO;
        });
    }

    /**
     * 构建会计科目响应对象
     *
     * @param subject 会计科目
     * @return 会计科目响应对象
     */
    private FmsSubjectRespVO buildSubjectRespVO(FmsSubjectDO subject) {
        return subject == null ? null : CollUtil.getFirst(buildSubjectRespVOList(Collections.singletonList(subject)));
    }
}
