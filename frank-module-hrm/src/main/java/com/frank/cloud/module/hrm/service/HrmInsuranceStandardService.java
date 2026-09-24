package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceStandardProjectRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmInsuranceStandardTypeRespVO;

import java.util.List;

public interface HrmInsuranceStandardService {

    /**
     * 获取指定地区的标准参保方案类型
     *
     * @param areaId 地区编号
     * @return 标准参保方案类型列表
     */
    List<HrmInsuranceStandardTypeRespVO> getStandardTypeList(Integer areaId);

    /**
     * 获取指定地区和方案类型的标准参保项目
     *
     * @param areaId   地区编号
     * @param typeCode 方案类型编码
     * @return 标准参保项目列表
     */
    List<HrmInsuranceStandardProjectRespVO> getStandardProjectList(Integer areaId, String typeCode);
}
