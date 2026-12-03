package com.sqx.modules.activity.controller;

import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.activity.entity.ActivityApply;
import com.sqx.modules.activity.service.ActivityApplyService;
import com.sqx.modules.app.annotation.Login;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Api(value = "管理端-活动报名", tags = {"管理端-活动报名"})
@RequestMapping(value = "/activity")
public class ActivityApplyController {

    @Autowired
    private ActivityApplyService activityApplyService;

    @PostMapping("/insertActivityApply")
    @ApiOperation("发起报名")
    public Result insertActivityApply(@RequestBody ActivityApply activityApply, Long userId){
        activityApply.setUserId(userId);
        return activityApplyService.insertActivityApply(activityApply);
    }

    @PostMapping("/shopInsertActivityApply")
    @ApiOperation("商家添加报名者")
    public Result shopInsertActivityApply(@RequestBody ActivityApply activityApply){
        return activityApplyService.shopInsertActivityApply(activityApply);
    }

    @PostMapping("/payActivityApply")
    @ApiOperation("支付报名")
    public Result payActivityApply(Long activityApplyId){
        return activityApplyService.payActivityApply(activityApplyId);
    }

    @PostMapping("/cancelActivityApply")
    @ApiOperation("取消报名")
    public Result cancelActivityApply(Long activityApplyId){
        return activityApplyService.cancelActivityApply(activityApplyId);
    }

    @GetMapping("/selectActivityApplyList")
    @ApiOperation("查询报名列表")
    public Result selectActivityApplyList(Integer page,Integer limit,Long activityId, String applyName, String applyPhone, Integer status,
                                          String userName, String phone,Long userId,Long registerBatch,String search, Integer noPk,
                                          String roundNums,String activityName){
        return Result.success().put("data",new PageUtils(activityApplyService.selectActivityApplyList(page, limit, activityId, applyName,
                applyPhone, status, userName, phone,userId,registerBatch,search,noPk,roundNums,activityName)));
    }

    @GetMapping("/selectActivityApplyDetails")
    @ApiOperation("查询报名详情")
    public Result selectActivityApplyDetails(Long activityApplyId){
        return Result.success().put("data",activityApplyService.selectActivityApplyDetails(activityApplyId));
    }

    @GetMapping("/selectActivityApplyRoundList")
    @ApiOperation("查询赛事榜单")
    public Result selectActivityApplyRoundList(Integer page,Integer limit, Long activityId){
        return Result.success().put("data",new PageUtils(activityApplyService.selectActivityApplyRoundList(page, limit, activityId)));
    }

    @GetMapping("/selectNewActivityApply")
    @ApiOperation("查询最大几报名的人")
    public Result selectNewActivityApply(Long activityId){
        return Result.success().put("data",activityApplyService.selectNewActivityApply(activityId));
    }

}
