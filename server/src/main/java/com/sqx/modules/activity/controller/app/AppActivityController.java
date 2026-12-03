package com.sqx.modules.activity.controller.app;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.activity.entity.Activity;
import com.sqx.modules.activity.service.ActivityApplyService;
import com.sqx.modules.activity.service.ActivityService;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.app.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestController
@Api(value = "用户端-活动赛事", tags = {"用户端-活动赛事"})
@RequestMapping(value = "/app/activity")
public class AppActivityController {

    @Autowired
    private ActivityService activityService;
    @Autowired
    private ActivityApplyService activityApplyService;

    @Login
    @PostMapping("/insertActivity")
    @ApiOperation("发布赛事")
    public Result insertActivity(@RequestBody Activity activity, @RequestAttribute Long userId){
        activity.setUserId(userId);
        activity.setStatus(1);
        activity.setStageType(0);
        activity.setCreateTime(DateUtils.format(new Date()));
        if (activity.getAdvanceNum() <= 0 || (activity.getAdvanceNum() & (activity.getAdvanceNum() - 1)) != 0) {
            return Result.error("仅支持4/8/16/32等2的整数次幂强数！");
        }
        activityService.save(activity);
        return Result.success();
    }

    @Login
    @PostMapping("/updateActivity")
    @ApiOperation("修改赛事")
    public Result updateActivity(@RequestBody Activity activity){
        activityService.updateById(activity);
        return Result.success();
    }

    @Login
    @PostMapping("/startActivity")
    @ApiOperation("开始赛事（海选状态）")
    public Result startActivity(Long activityId){
        activityService.startActivity(activityId);
        return Result.success();
    }

    @Login
    @PostMapping("/startActivity2")
    @ApiOperation("开始赛事（正赛）")
    public Result startActivity2(Long activityId){
        activityService.startActivity2(activityId);
        return Result.success();
    }

    @Login
    @PostMapping("/cancelActivity")
    @ApiOperation("取消赛事")
    public Result cancelActivity(Long activityId, @RequestAttribute Long userId){
        return activityService.cancelActivity(activityId, userId,null);
    }

    @Login
    @PostMapping("/closeActivity")
    @ApiOperation("结束赛事")
    public Result closeActivity(Long activityId, @RequestAttribute Long userId){
        return activityService.closeActivity(activityId, userId,null);
    }

    @Login
    @PostMapping("/deleteActivity")
    @ApiOperation("删除赛事")
    public Result deleteActivity(Long activityId){
        activityService.removeById(activityId);
        return Result.success();
    }


    @GetMapping("/selectActivityList")
    @ApiOperation("查询赛事列表")
    public Result selectActivityList(Integer page,Integer limit,String activityName,Integer status,String city,
                                     String userName,String phone,Long userId,Long refereesUserId){
        return Result.success().put("data",new PageUtils(activityService.selectActivityList(page, limit, activityName, status,
                city, userName, phone,userId,refereesUserId)));
    }


    @GetMapping("/selectActivityDetails")
    @ApiOperation("查询赛事详情")
    public Result selectActivityDetails(Long activityId){
        return Result.success().put("data",activityService.selectActivityDetails(activityId));
    }

    @Login
    @GetMapping("/selectShopData")
    @ApiOperation("商家数据统计")
    public Result selectShopData(@RequestAttribute Long userId){
        //总活动
        int activityCount = activityService.count(new QueryWrapper<Activity>().eq("user_id", userId));
        //总参赛人
        Integer activityApplyCount = activityApplyService.selectActivityApplyCountByUserId(userId);
        //总收益
        Double activityApplyMoney = activityApplyService.selectActivityApplyMoneyByUserId(userId);
        //赛事管理
        //报名中
        int activityCount1 = activityService.count(new QueryWrapper<Activity>().eq("status",1).eq("user_id", userId));
        //已结束
        int activityCount4 = activityService.count(new QueryWrapper<Activity>().eq("status",3).eq("user_id", userId));

        Map<String,Object> result=new HashMap<>();
        result.put("activityCount",activityCount);
        result.put("activityApplyCount",activityApplyCount);
        result.put("activityApplyMoney",activityApplyMoney);
        result.put("activityCount1",activityCount1);
        result.put("activityCount4",activityCount4);
        return Result.success().put("data",result);
    }

}
