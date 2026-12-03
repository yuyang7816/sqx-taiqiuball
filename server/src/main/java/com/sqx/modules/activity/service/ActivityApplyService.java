package com.sqx.modules.activity.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.activity.entity.ActivityApply;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;

public interface ActivityApplyService extends IService<ActivityApply> {

    Result insertActivityApply(ActivityApply activityApply);

    Result shopInsertActivityApply(ActivityApply activityApply);

    Result payActivityApply(Long activityApplyId);

    Result cancelActivityApply(Long activityApplyId);

    IPage<ActivityApply> selectActivityApplyList(Integer page, Integer limit,Long activityId, String applyName, String applyPhone, Integer status,
                                                 String userName, String phone,Long userId,Long registerBatch,String search, Integer noPk,
                                                 String roundNums,String activityName);

    ActivityApply selectActivityApplyDetails(Long activityApplyId);

    IPage<Map<String,String>> selectActivityApplyRoundList(Integer page,Integer limit, Long activityId);

    Integer selectActivityApplyCountByUserId(Long userId);

    Double selectActivityApplyMoneyByUserId(Long userId);

    ActivityApply selectNewActivityApply(Long activityId);

}
