package com.frank.cloud.module.hrm.service;

import com.frank.cloud.module.hrm.entity.HrmEmployeeCertificateDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeCertificateSaveReqVO;

import javax.validation.Valid;
import java.util.List;

public interface HrmEmployeeCertificateService {

    /**
     * 创建员工证书
     *
     * @param reqVO 创建员工证书请求
     * @return 员工证书 Id
     */
    Long createCertificate(@Valid HrmEmployeeCertificateSaveReqVO reqVO);

    /**
     * 更新员工证书
     *
     * @param reqVO 更新员工证书请求
     */
    void updateCertificate(@Valid HrmEmployeeCertificateSaveReqVO reqVO);

    /**
     * 删除员工证书
     *
     * @param id 员工证书 Id
     */
    void deleteCertificate(Long id);

    /**
     * 校验员工证书是否存在
     *
     * @param id 证书 Id
     * @return 员工证书
     */
    HrmEmployeeCertificateDO validateCertificateExists(Long id);

    /**
     * 获取员工证书列表
     *
     * @param employeeId 员工 Id
     * @return 员工证书列表
     */
    List<HrmEmployeeCertificateDO> getCertificateListByEmployeeId(Long employeeId);
}
