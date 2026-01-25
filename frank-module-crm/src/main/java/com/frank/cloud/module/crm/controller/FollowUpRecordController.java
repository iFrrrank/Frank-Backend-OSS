package com.frank.cloud.module.crm.controller;

import com.frank.cloud.framework.common.pojo.CommonResult;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.collection.MapUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.api.AdminUserApi;
import com.frank.cloud.module.api.dto.AdminUserRespDTO;
import com.frank.cloud.module.crm.entity.BusinessDO;
import com.frank.cloud.module.crm.entity.ContactDO;
import com.frank.cloud.module.crm.entity.FollowUpRecordDO;
import com.frank.cloud.module.crm.entity.vo.BusinessRespVO;
import com.frank.cloud.module.crm.entity.vo.FollowUpRecordPageReqVO;
import com.frank.cloud.module.crm.entity.vo.FollowUpRecordRespVO;
import com.frank.cloud.module.crm.entity.vo.FollowUpRecordSaveReqVO;
import com.frank.cloud.module.crm.service.BusinessService;
import com.frank.cloud.module.crm.service.ContactService;
import com.frank.cloud.module.crm.service.FollowUpRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.ArrayList;
import java.util.Map;

import static com.frank.cloud.framework.common.pojo.CommonResult.success;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSet;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertSetByFlatMap;
import static com.frank.cloud.framework.security.core.util.SecurityFrameworkUtils.getLoginUserId;

@Tag(name = "管理后台 - 跟进记录")
@RestController
@RequestMapping("/crm/follow-up-record")
@Validated
public class FollowUpRecordController {

    @Resource
    private FollowUpRecordService followUpRecordService;

    @Resource
    private ContactService contactService;

    @Resource
    private BusinessService businessService;

    @Resource
    private AdminUserApi adminUserApi;

    /**
     * 创建跟进记录
     *
     * @param createReqVO 创建跟进记录请求
     * @return 跟进记录 Id
     */
    @PostMapping("/create")
    @Operation(summary = "创建跟进记录")
    public CommonResult<Long> createFollowUpRecord(@Valid @RequestBody FollowUpRecordSaveReqVO createReqVO) {
        return success(followUpRecordService.createFollowUpRecord(createReqVO));
    }

    /**
     * 删除跟进记录
     *
     * @param id 跟进记录 Id
     * @return 删除跟进记录是否成功
     */
    @DeleteMapping("/delete")
    @Operation(summary = "删除跟进记录")
    @Parameter(name = "id", description = "跟进记录 Id", required = true)
    public CommonResult<Boolean> deleteFollowUpRecord(@RequestParam("id") Long id) {
        followUpRecordService.deleteFollowUpRecord(id, getLoginUserId());
        return success(true);
    }

    /**
     * 获取跟进记录
     *
     * @param id 跟进记录 Id
     * @return 跟进记录
     */
    @GetMapping("/get")
    @Operation(summary = "获取跟进记录")
    @Parameter(name = "id", description = "跟进记录 Id", required = true, example = "1024")
    public CommonResult<FollowUpRecordRespVO> getFollowUpRecord(@RequestParam("id") Long id) {
        FollowUpRecordDO followUpRecord = followUpRecordService.getFollowUpRecord(id);
        return success(BeanUtils.toBean(followUpRecord, FollowUpRecordRespVO.class));
    }

    /**
     * 获取跟进记录分页列表
     *
     * @param pageReqVO 跟进记录分页请求
     * @return 跟进记录分页列表
     */
    @GetMapping("/page")
    @Operation(summary = "获取跟进记录分页列表")
    public CommonResult<PageResult<FollowUpRecordRespVO>> getFollowUpRecordPage(@Valid FollowUpRecordPageReqVO pageReqVO) {
        PageResult<FollowUpRecordDO> pageResult = followUpRecordService.getFollowUpRecordPage(pageReqVO);
        // 1.1 查询联系人和商机
        Map<Long, ContactDO> contactMap = contactService.getContactMap(convertSetByFlatMap(pageResult.getList(), item -> item.getContactIds().stream()));
        Map<Long, BusinessDO> businessMap = businessService.getBusinessMap(convertSetByFlatMap(pageResult.getList(), item -> item.getBusinessIds().stream()));
        // 1.2 查询用户
        Map<Long, AdminUserRespDTO> userMap = adminUserApi.getUserMap(convertSet(pageResult.getList(), item -> Long.valueOf(item.getCreator())));
        // 2. 拼接数据
        PageResult<FollowUpRecordRespVO> voPageResult = BeanUtils.toBean(pageResult, FollowUpRecordRespVO.class, record -> {
            // 2.1 设置联系人和商机信息
            record.setBusinesses(new ArrayList<>()).setContacts(new ArrayList<>());
            record.getContactIds().forEach(id -> MapUtils.findAndThen(contactMap, id, contact ->
                    record.getContacts().add(new BusinessRespVO().setId(contact.getId()).setName(contact.getName()))));
            record.getBusinessIds().forEach(id -> MapUtils.findAndThen(businessMap, id, business ->
                    record.getBusinesses().add(new BusinessRespVO().setId(business.getId()).setName(business.getName()))));
            // 2.2 设置用户信息
            MapUtils.findAndThen(userMap, Long.valueOf(record.getCreator()), user -> record.setCreatorName(user.getNickname()));
        });
        return success(voPageResult);
    }
}
