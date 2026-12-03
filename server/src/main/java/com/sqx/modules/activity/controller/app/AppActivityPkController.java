package com.sqx.modules.activity.controller.app;

import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.activity.entity.Activity;
import com.sqx.modules.activity.entity.ActivityPk;
import com.sqx.modules.activity.service.ActivityPkService;
import com.sqx.modules.activity.service.ActivityService;
import com.sqx.modules.app.annotation.Login;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@RestController
@Api(value = "用户端-活动赛事pk", tags = {"用户端-活动赛事pk"})
@RequestMapping(value = "/app/activityPk")
public class AppActivityPkController {

    @Autowired
    private ActivityPkService activityPkService;

    @Login
    @PostMapping("/insertActivityPk")
    @ApiOperation("添加pk")
    public Result insertActivityPk(@RequestBody ActivityPk activityPk){
        return activityPkService.insertActivityPk(activityPk);
    }

    @Login
    @PostMapping("/insertActivityPkList")
    @ApiOperation("批量添加pk")
    public Result insertActivityPkList(String activityApplyIds,Integer matchResult,String matchName){
        return activityPkService.insertActivityPkList(activityApplyIds, matchResult, matchName);
    }

    @Login
    @PostMapping("/updateActivityPk")
    @ApiOperation("修改比赛pk")
    public Result updateActivityPk(@RequestBody ActivityPk activityPk){
        return activityPkService.updateActivityPk(activityPk);
    }

    @Login
    @PostMapping("/updateActivityPkDetails")
    @ApiOperation("修改比赛谁赢了")
    public Result updateActivityPkDetails(Long activityPkId,Long winnerId){
        return activityPkService.updateActivityPkDetails(activityPkId,winnerId);
    }

    @Login
    @PostMapping("/deleteActivityPk")
    @ApiOperation("删除比赛pk")
    public Result deleteActivityPk(Long activityPkId){
        activityPkService.removeById(activityPkId);
        return Result.success();
    }

    @Login
    @GetMapping("/selectActivityPkList")
    @ApiOperation("查询比赛pk列表")
    public Result selectActivityPkList(Integer page,Integer limit,Long activityId,Long activityApplyId,Integer status,
                                       String applyName,String applyPhone, String matchName,String search,Long userId){
        return Result.success().put("data",new PageUtils(activityPkService.selectActivityPkList(page, limit, activityId, activityApplyId,
                status, applyName, applyPhone, matchName, search,userId)));
    }

    @Login
    @GetMapping("/selectActivityPkBracketList")
    @ApiOperation("查询赛事正赛晋级图")
    public Result selectActivityPkBracketList(Long activityId){
        return activityPkService.selectActivityPkBracketList(activityId);
    }

    @GetMapping("/selectNewActivityApply")
    @ApiOperation("查询最大的组pk的人")
    public Result selectNewActivityApply(Long activityId){
        return Result.success().put("data",activityPkService.selectNewActivityPk(activityId));
    }



}
