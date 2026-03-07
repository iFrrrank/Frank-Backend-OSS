package com.frank.cloud.module.api.dto;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 拼团记录的创建 Response DTO
 */
@Data
@Accessors(chain = true)
public class CombinationRecordCreateRespDTO {

    /**
     * 拼团活动 Id
     * 关联 CombinationActivityDO 的 id 字段
     */
    private Long combinationActivityId;

    /**
     * 拼团团长 Id
     * 关联 CombinationRecordDO 的 headId 字段
     */
    private Long combinationHeadId;

    /**
     * 拼团记录 Id
     * 关联 CombinationRecordDO 的 id 字段
     */
    private Long combinationRecordId;
}
