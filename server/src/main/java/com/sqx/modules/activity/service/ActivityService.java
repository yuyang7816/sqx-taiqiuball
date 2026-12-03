package com.sqx.modules.activity.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.activity.entity.Activity;

public interface ActivityService extends IService<Activity> {

    IPage<Activity> selectActivityList(Integer page, Integer limit, String activityName, Integer status, String city, String userName,
                                       String phone,Long userId,Long refereesUserId);

    Result selectActivityDetails(Long activityId);

    Result startActivity(Long activityId);

    Result startActivity2(Long activityId);

    Result cancelActivity(Long activityId, Long userId,Integer isAdmin);

    Result closeActivity(Long activityId, Long userId,Integer isAdmin);

    int queryActivityCount(int type, String date);

}
