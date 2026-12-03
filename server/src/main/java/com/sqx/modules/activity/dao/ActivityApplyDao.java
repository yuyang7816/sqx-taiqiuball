package com.sqx.modules.activity.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.activity.entity.ActivityApply;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;


@Mapper
public interface ActivityApplyDao extends BaseMapper<ActivityApply> {


    IPage<ActivityApply> selectActivityApplyList(Page<ActivityApply> page, Long activityId, String applyName, String applyPhone, Integer status,
                                                 String userName, String phone, Long userId, Long registerBatch, String search, Integer noPk,
                                                 List<Integer> roundNums,String activityName);

    IPage<Map<String,String>> selectActivityApplyRoundList(Page<Map<String,String>> page,Long activityId);

    Integer selectActivityApplyCountByUserId(Long userId);

    Double selectActivityApplyMoneyByUserId(Long userId);

    List<ActivityApply> selectCloseActivityApplyList(String time);

}
