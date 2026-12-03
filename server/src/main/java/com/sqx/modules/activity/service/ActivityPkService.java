package com.sqx.modules.activity.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.activity.entity.ActivityPk;

public interface ActivityPkService extends IService<ActivityPk> {

    Result insertActivityPk(ActivityPk activityPk);

    Result insertActivityPkList(String activityApplyIds,Integer matchResult,String matchName);

    Result updateActivityPk(ActivityPk activityPk);

    Result updateActivityPkDetails(Long activityPkId,Long winnerId);

    IPage<ActivityPk> selectActivityPkList(Integer page,Integer limit,Long activityId,Long activityApplyId,Integer status,
                                           String applyName,String applyPhone, String matchName,String search,Long userId);

    ActivityPk selectActivityPkLimit1ByActivityApplyId(Long activityApplyId,Long activityId);

    Result selectActivityPkBracketList(Long activityId);

    ActivityPk selectNewActivityPk(Long activityId);

}
