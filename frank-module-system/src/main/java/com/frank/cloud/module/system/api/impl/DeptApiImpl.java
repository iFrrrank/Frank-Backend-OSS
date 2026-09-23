package com.frank.cloud.module.system.api.impl;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.DeptApi;
import com.frank.cloud.module.api.dto.DeptRespDTO;
import com.frank.cloud.module.system.entity.SystemDeptDO;
import com.frank.cloud.module.system.service.SystemDeptService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Collection;
import java.util.List;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;

@RestController
@Validated
public class DeptApiImpl implements DeptApi {

    @Resource
    private SystemDeptService deptService;

    @Override
    public CommonResult<DeptRespDTO> getDept(Long id) {
        SystemDeptDO dept = deptService.getDept(id);
        return success(BeanUtils.toBean(dept, DeptRespDTO.class));
    }

    @Override
    public CommonResult<List<DeptRespDTO>> getDeptList(Collection<Long> ids) {
        List<SystemDeptDO> depts = deptService.getDeptList(ids);
        return success(BeanUtils.toBean(depts, DeptRespDTO.class));
    }

    @Override
    public CommonResult<Boolean> validateDeptList(Collection<Long> ids) {
        deptService.validateDeptList(ids);
        return success(true);
    }

    @Override
    public CommonResult<List<DeptRespDTO>> getChildDeptList(Long id) {
        List<SystemDeptDO> depts = deptService.getChildDeptList(id);
        return success(BeanUtils.toBean(depts, DeptRespDTO.class));
    }

    @Override
    public CommonResult<List<DeptRespDTO>> getChildDeptList(Collection<Long> ids) {
        List<SystemDeptDO> depts = deptService.getChildDeptList(ids);
        return success(BeanUtils.toBean(depts, DeptRespDTO.class));
    }

    @Override
    public CommonResult<List<DeptRespDTO>> getParentDeptList(Long id) {
        List<SystemDeptDO> depts = deptService.getParentDeptList(id);
        return success(BeanUtils.toBean(depts, DeptRespDTO.class));
    }
}
