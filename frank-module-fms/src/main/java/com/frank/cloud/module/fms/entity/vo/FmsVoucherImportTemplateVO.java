package com.frank.cloud.module.fms.entity.vo;

import com.frank.cloud.module.fms.entity.FmsAuxiliaryItemDO;
import com.frank.cloud.module.fms.entity.FmsAuxiliaryTypeDO;
import com.frank.cloud.module.fms.entity.FmsSubjectDO;
import com.frank.cloud.module.fms.entity.FmsVoucherWordDO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * FMS 凭证导入模板 VO
 */
@Data
@Accessors(chain = true)
@AllArgsConstructor
public class FmsVoucherImportTemplateVO {

    /**
     * 凭证字数组
     */
    private List<FmsVoucherWordDO> voucherWords;

    /**
     * 科目数组
     */
    private List<FmsSubjectDO> subjects;

    /**
     * 辅助核算类别数组
     */
    private List<FmsAuxiliaryTypeDO> auxiliaryTypes;

    /**
     * 辅助核算项目数组
     */
    private List<FmsAuxiliaryItemDO> auxiliaryItems;
}
