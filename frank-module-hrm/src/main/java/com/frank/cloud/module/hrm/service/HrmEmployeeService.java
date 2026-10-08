package com.frank.cloud.module.hrm.service;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.hrm.entity.HrmEmployeeChangeRecordDO;
import com.frank.cloud.module.hrm.entity.HrmEmployeeDO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeCancelQuitReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeConfirmEntryReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeConvertToFullTimeReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeCreateFromUserReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeDemoteReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeImportExcelVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeImportRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeListReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeNotifyRespVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeePageReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeePromoteReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeQuitReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeRegularReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeRehireReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeSaveReqVO;
import com.frank.cloud.module.hrm.entity.vo.HrmEmployeeTransferReqVO;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;


public interface HrmEmployeeService {

    /**
     * 创建员工档案
     *
     * @param createReqVO 创建员工档案请求
     * @return 员工档案 Id
     */
    Long createEmployee(@Valid HrmEmployeeSaveReqVO createReqVO);

    /**
     * 校验员工档案是否存在
     *
     * @param id 员工档案 Id
     * @return 员工档案
     */
    HrmEmployeeDO validateEmployeeExists(Long id);

    /**
     * 从未建档后台用户批量创建员工档案
     *
     * @param createReqVOList 创建员工档案请求列表
     * @return 员工档案 Ids
     */
    List<Long> createEmployeeList(@Valid List<HrmEmployeeCreateFromUserReqVO> createReqVOList);

    /**
     * 获取已经建立员工档案的后台用户 Ids
     *
     * @return 已经建立员工档案的后台用户 Ids
     */
    List<Long> getBoundUserIdList();

    /**
     * 发送填写员工档案通知
     *
     * @param employeeIds 员工 Ids
     * @return 发送结果
     */
    HrmEmployeeNotifyRespVO sendEmployeeProfileFillMessage(List<Long> employeeIds);

    /**
     * 更新员工档案
     *
     * @param updateReqVO 更新员工档案请求
     */
    void updateEmployee(@Valid HrmEmployeeSaveReqVO updateReqVO);

    /**
     * 删除员工档案
     *
     * @param id 员工档案 Id
     */
    void deleteEmployee(Long id);

    /**
     * 批量删除员工档案
     *
     * @param ids 员工档案 Ids
     */
    void deleteEmployeeList(@NotEmpty List<Long> ids);

    /**
     * 获取员工档案 Map
     *
     * @param ids 员工档案编号集合
     * @return 员工档案 Map
     */
    default Map<Long, HrmEmployeeDO> getEmployeeMap(Collection<Long> ids) {
        return convertMap(getEmployeeListByIds(ids), HrmEmployeeDO::getId);
    }

    /**
     * 获取员工档案列表
     *
     * @param ids 员工档案 Ids
     * @return 员工档案列表
     */
    List<HrmEmployeeDO> getEmployeeListByIds(Collection<Long> ids);

    /**
     * 获取员工档案
     *
     * @param id 员工档案 Id
     * @return 员工档案
     */
    HrmEmployeeDO getEmployee(Long id);

    /**
     * 确认员工入职
     *
     * @param reqVO 确认员工入职请求
     */
    void confirmEmployeeEntry(@Valid HrmEmployeeConfirmEntryReqVO reqVO);

    /**
     * 办理离职员工再入职
     *
     * @param reqVO 员工再入职请求
     */
    void rehireEmployee(@Valid HrmEmployeeRehireReqVO reqVO);

    /**
     * 办理员工转正
     *
     * @param reqVO 员工转正请求
     */
    void regularEmployee(@Valid HrmEmployeeRegularReqVO reqVO);

    /**
     * 应用一条员工异动记录
     *
     * @param changeRecord 异动记录
     * @return 应用员工异动记录是否成功
     */
    boolean applyEmployeeChange(HrmEmployeeChangeRecordDO changeRecord);

    /**
     * 办理员工调岗
     *
     * @param reqVO 员工调岗请求
     */
    void transferEmployee(@Valid HrmEmployeeTransferReqVO reqVO);

    /**
     * 办理员工晋升
     *
     * @param reqVO 员工晋升请求
     */
    void promoteEmployee(@Valid HrmEmployeePromoteReqVO reqVO);

    /**
     * 办理员工降级
     *
     * @param reqVO 员工降级请求
     */
    void demoteEmployee(@Valid HrmEmployeeDemoteReqVO reqVO);

    /**
     * 办理员工转为全职
     *
     * @param reqVO 员工转全职请求
     */
    void convertEmployeeToFullTime(@Valid HrmEmployeeConvertToFullTimeReqVO reqVO);

    /**
     * 办理员工离职
     *
     * @param reqVO 员工离职请求
     */
    void quitEmployee(@Valid HrmEmployeeQuitReqVO reqVO);

    /**
     * 取消员工离职
     *
     * @param reqVO 员工离职请求
     */
    void cancelEmployeeQuit(@Valid HrmEmployeeCancelQuitReqVO reqVO);

    /**
     * 获取员工档案分页列表
     *
     * @param pageReqVO 员工档案分页请求
     * @return 员工档案分页列表
     */
    PageResult<HrmEmployeeDO> getEmployeePage(HrmEmployeePageReqVO pageReqVO);

    /**
     * 获取员工档案列表
     *
     * @param listReqVO 获取员工档案请求
     * @return 员工档案列表
     */
    List<HrmEmployeeDO> getEmployeeList(HrmEmployeeListReqVO listReqVO);

    /**
     * 导入员工档案
     *
     * @param importEmployees   导入员工列表
     * @param duplicateStrategy 重复员工处理策略
     * @return 导入结果
     */
    HrmEmployeeImportRespVO importEmployeeList(List<HrmEmployeeImportExcelVO> importEmployees, Integer duplicateStrategy);

    /**
     * 校验员工档案是否存在，并锁定员工记录
     *
     * @param id 员工档案 Id
     * @return 员工档案
     */
    HrmEmployeeDO validateEmployeeExistsForUpdate(Long id);

    /**
     * 获取员工状态数量
     *
     * @param pageReqVO 员工状态数量分页请求
     * @return 员工状态与数量的映射
     */
    Map<Integer, Long> getEmployeeStatusCount(HrmEmployeePageReqVO pageReqVO);

    /**
     * 获取各部门在职员工的聘用形式数量
     *
     * @return 部门 Id、聘用形式与数量的映射
     */
    Map<Long, Map<Integer, Long>> getEmployeeCountMapByDeptAndType();

    /**
     * 获取后台用户对应的员工档案
     *
     * @param userId 后台用户 Id
     * @return 员工档案
     */
    HrmEmployeeDO getEmployeeByUserId(Long userId);

    /**
     * 校验当前用户对应的员工档案是否存在
     *
     * @param userId 系统用户 Id
     * @return 员工档案
     */
    HrmEmployeeDO validateEmployeeBySelf(Long userId);

    /**
     * 校验员工档案是否都存在
     *
     * @param ids 员工档案 Ids
     */
    void validateEmployeeListExists(Collection<Long> ids);

    /**
     * 获取指定部门的员工列表
     *
     * @param deptIds 部门 Ids
     * @return 员工列表
     */
    List<HrmEmployeeDO> getEmployeeListByDeptIds(Collection<Long> deptIds);

    /**
     * 获取招聘候选人对应的员工
     *
     * @param candidateId 招聘候选人 Id
     * @return 员工
     */
    HrmEmployeeDO getEmployeeByCandidateId(Long candidateId);

    /**
     * 获取招聘候选人对应的员工 Map
     *
     * @param candidateIds 招聘候选人 Ids
     * @return 招聘候选人 Id 与员工的映射
     */
    default Map<Long, HrmEmployeeDO> getEmployeeMapByCandidateIds(Collection<Long> candidateIds) {
        return convertMap(getEmployeeListByCandidateIds(candidateIds), HrmEmployeeDO::getCandidateId);
    }

    /**
     * 获取招聘候选人对应的员工列表
     *
     * @param candidateIds 招聘候选人 Ids
     * @return 员工列表
     */
    List<HrmEmployeeDO> getEmployeeListByCandidateIds(Collection<Long> candidateIds);

    /**
     * 将指定招聘渠道的员工迁移到新渠道
     *
     * @param channelId    原招聘渠道编号
     * @param newChannelId 新招聘渠道编号
     */
    void updateEmployeeChannelByChannelId(Long channelId, Long newChannelId);

    /**
     * 校验员工档案是否都处于指定入职状态
     *
     * @param ids         员工档案编号集合
     * @param entryStatus 入职状态
     */
    void validateEmployeeListByEntryStatus(Collection<Long> ids, Integer entryStatus);

    /**
     * 获取指定工号的员工档案
     *
     * @param jobNumber 工号
     * @return 员工档案
     */
    HrmEmployeeDO getEmployeeByJobNumber(String jobNumber);
}
