package com.frank.cloud.module.member.entity.convert;

import com.frank.cloud.framework.common.pojo.PageResult;
import com.frank.cloud.module.api.dto.MemberUserRespDTO;
import com.frank.cloud.module.member.entity.MemberGroupDO;
import com.frank.cloud.module.member.entity.MemberLevelDO;
import com.frank.cloud.module.member.entity.MemberTagDO;
import com.frank.cloud.module.member.entity.MemberUserDO;
import com.frank.cloud.module.member.entity.vo.MemberUserRespVO;
import com.frank.cloud.module.member.entity.vo.MemberUserUpdateReqVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.Map;

import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertList;
import static com.frank.cloud.framework.common.util.collection.CollectionUtils.convertMap;

@Mapper(uses = {MemberAddressConvert.class})
public interface MemberUserConvert {

    MemberUserConvert INSTANCE = Mappers.getMapper(MemberUserConvert.class);

    MemberUserDO convert(MemberUserUpdateReqVO bean);

    MemberUserRespDTO convert2(MemberUserDO bean);

    @Mapping(source = "areaId", target = "areaName", qualifiedByName = "convertAreaIdToAreaName")
    MemberUserRespVO convert03(MemberUserDO bean);

    List<MemberUserRespDTO> convertList2(List<MemberUserDO> list);

    PageResult<MemberUserRespVO> convertPage(PageResult<MemberUserDO> page);

    default PageResult<MemberUserRespVO> convertPage(PageResult<MemberUserDO> pageResult, List<MemberTagDO> tags, List<MemberLevelDO> levels, List<MemberGroupDO> groups) {
        PageResult<MemberUserRespVO> result = convertPage(pageResult);
        // 处理关联数据
        Map<Long, String> tagMap = convertMap(tags, MemberTagDO::getId, MemberTagDO::getName);
        Map<Long, String> levelMap = convertMap(levels, MemberLevelDO::getId, MemberLevelDO::getName);
        Map<Long, String> groupMap = convertMap(groups, MemberGroupDO::getId, MemberGroupDO::getName);
        // 填充关联数据
        result.getList().forEach(user -> {
            user.setTagNames(convertList(user.getTagIds(), tagMap::get));
            user.setLevelName(levelMap.get(user.getLevelId()));
            user.setGroupName(groupMap.get(user.getGroupId()));
        });
        return result;
    }
}
