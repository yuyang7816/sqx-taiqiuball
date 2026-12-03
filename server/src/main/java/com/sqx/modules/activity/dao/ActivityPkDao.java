package com.sqx.modules.activity.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.activity.entity.Activity;
import com.sqx.modules.activity.entity.ActivityPk;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


@Mapper
public interface ActivityPkDao extends BaseMapper<ActivityPk> {


    IPage<ActivityPk> selectActivityPkList(Page<ActivityPk> page,Long activityId,Long activityApplyId,Integer status,String applyName,String applyPhone,
                                           String matchName,String search,Long userId);

    ActivityPk selectActivityPkLimit1ByActivityApplyId(Long activityApplyId,Long activityId);

    List<ActivityPk> selectActivityPkBracketList(Long activityId,Integer pkType);

}
