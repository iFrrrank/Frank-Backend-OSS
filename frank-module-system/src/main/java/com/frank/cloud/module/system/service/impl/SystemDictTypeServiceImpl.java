package com.frank.cloud.module.system.service.impl;

import cn.hutool.core.util.StrUtil;
import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.framework.common.util.date.LocalDateTimeUtils;
import com.frank.cloud.framework.common.util.object.BeanUtils;
import com.frank.cloud.module.system.entity.SystemDictTypeDO;
import com.frank.cloud.module.system.entity.vo.SystemDictTypePageReqVO;
import com.frank.cloud.module.system.entity.vo.SystemDictTypeSaveReqVO;
import com.frank.cloud.module.system.mapper.SystemDictTypeMapper;
import com.frank.cloud.module.system.service.SystemDictDataService;
import com.frank.cloud.module.system.service.SystemDictTypeService;
import com.google.common.annotations.VisibleForTesting;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;

import static com.frank.cloud.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DICT_TYPE_HAS_CHILDREN;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DICT_TYPE_NAME_DUPLICATE;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DICT_TYPE_NOT_EXISTS;
import static com.frank.cloud.module.constants.ErrorCodeConstants.DICT_TYPE_TYPE_DUPLICATE;

@Service
public class SystemDictTypeServiceImpl implements SystemDictTypeService {

    @Resource
    private SystemDictTypeMapper dictTypeMapper;

    @Resource
    private SystemDictDataService dictDataService;

    /**
     * 创建字典类型
     *
     * @param createReqVO 创建字典类型请求
     * @return 字典类型 Id
     */
    @Override
    public Long createDictType(SystemDictTypeSaveReqVO createReqVO) {
        // 校验字典类型的名字是否唯一
        validateDictTypeNameUnique(null, createReqVO.getName());
        // 校验字典类型的类型是否唯一
        validateDictTypeUnique(null, createReqVO.getType());

        // 插入字典类型
        SystemDictTypeDO dictType = BeanUtils.toBean(createReqVO, SystemDictTypeDO.class);
        dictType.setDeletedTime(LocalDateTimeUtils.EMPTY); // 唯一索引，避免 null 值
        dictTypeMapper.insert(dictType);
        return dictType.getId();
    }

    /**
     * 修改字典类型
     *
     * @param updateReqVO 修改字典类型请求
     */
    @Override
    public void updateDictType(SystemDictTypeSaveReqVO updateReqVO) {
        // 校验自己是否存在
        validateDictTypeExists(updateReqVO.getId());
        // 校验字典类型的名字是否唯一
        validateDictTypeNameUnique(updateReqVO.getId(), updateReqVO.getName());
        // 校验字典类型的类型是否唯一
        validateDictTypeUnique(updateReqVO.getId(), updateReqVO.getType());

        // 更新字典类型
        SystemDictTypeDO updateObj = BeanUtils.toBean(updateReqVO, SystemDictTypeDO.class);
        dictTypeMapper.updateById(updateObj);
    }

    /**
     * 删除字典类型
     *
     * @param id 字典类型 Id
     */
    @Override
    public void deleteDictType(Long id) {
        // 校验是否存在
        SystemDictTypeDO dictType = validateDictTypeExists(id);
        // 校验是否有字典数据
        if (dictDataService.getDictDataCountByDictType(dictType.getType()) > 0) {
            throw exception(DICT_TYPE_HAS_CHILDREN);
        }
        // 删除字典类型
        dictTypeMapper.updateToDelete(id, LocalDateTime.now());
    }

    /**
     * 批量删除字典类型
     *
     * @param ids 字典类型 Ids
     */
    @Override
    public void deleteDictTypeList(List<Long> ids) {
        // 1. 校验是否有字典数据
        List<SystemDictTypeDO> dictTypes = dictTypeMapper.selectByIds(ids);
        dictTypes.forEach(dictType -> {
            if (dictDataService.getDictDataCountByDictType(dictType.getType()) > 0) {
                throw exception(DICT_TYPE_HAS_CHILDREN);
            }
        });

        // 2. 批量删除字典类型
        LocalDateTime now = LocalDateTime.now();
        ids.forEach(id -> dictTypeMapper.updateToDelete(id, now));
    }

    /**
     * 获取字典类型详情
     *
     * @param type 字典类型
     * @return 字典类型详情
     */
    @Override
    public SystemDictTypeDO getDictType(String type) {
        return dictTypeMapper.selectByType(type);
    }

    /**
     * 获取字典类型详情
     *
     * @param id 字典类型 Id
     * @return 字典类型详情
     */
    @Override
    public SystemDictTypeDO getDictType(Long id) {
        return dictTypeMapper.selectById(id);
    }

    /**
     * 获取字典类型的分页列表
     *
     * @param pageReqVO 字典类型分页请求
     * @return 字典类型的分页列表
     */
    @Override
    public PageResult<SystemDictTypeDO> getDictTypePage(SystemDictTypePageReqVO pageReqVO) {
        return dictTypeMapper.selectPage(pageReqVO);
    }

    /**
     * 获取全部字典类型列表
     *
     * @return 全部字典类型列表
     */
    @Override
    public List<SystemDictTypeDO> getDictTypeList() {
        return dictTypeMapper.selectList();
    }

    /**
     * 校验字典类型的名字是否唯一
     *
     * @param id   字典类型 Id
     * @param name 字典类型名字
     */
    @VisibleForTesting
    void validateDictTypeNameUnique(Long id, String name) {
        SystemDictTypeDO dictType = dictTypeMapper.selectByName(name);
        if (dictType == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的字典类型
        if (id == null) {
            throw exception(DICT_TYPE_NAME_DUPLICATE);
        }
        if (!dictType.getId().equals(id)) {
            throw exception(DICT_TYPE_NAME_DUPLICATE);
        }
    }

    /**
     * 校验字典类型的类型是否唯一
     *
     * @param id   字典类型 Id
     * @param type 字典类型的类型
     */
    @VisibleForTesting
    void validateDictTypeUnique(Long id, String type) {
        if (StrUtil.isEmpty(type)) {
            return;
        }
        SystemDictTypeDO dictType = dictTypeMapper.selectByType(type);
        if (dictType == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的字典类型
        if (id == null) {
            throw exception(DICT_TYPE_TYPE_DUPLICATE);
        }
        if (!dictType.getId().equals(id)) {
            throw exception(DICT_TYPE_TYPE_DUPLICATE);
        }
    }

    /**
     * 校验自己是否存在
     *
     * @param id 字典类型 Id
     * @return 如果存在，返回字典类型
     */
    @VisibleForTesting
    SystemDictTypeDO validateDictTypeExists(Long id) {
        if (id == null) {
            return null;
        }
        SystemDictTypeDO dictType = dictTypeMapper.selectById(id);
        if (dictType == null) {
            throw exception(DICT_TYPE_NOT_EXISTS);
        }
        return dictType;
    }
}
