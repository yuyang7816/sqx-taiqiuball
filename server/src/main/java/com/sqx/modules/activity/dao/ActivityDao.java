package com.sqx.modules.activity.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.activity.entity.Activity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;


@Mapper
public interface ActivityDao extends BaseMapper<Activity> {

    IPage<Activity> selectActivityList(Page<Activity> page, String activityName, Integer status, String city,
                                       String userName, String phone,Long userId,Long refereesUserId);

    Activity selectActivityDetails(Long activityId);

    int queryActivityCount(@Param("type") int type, @Param("date") String date);

}
