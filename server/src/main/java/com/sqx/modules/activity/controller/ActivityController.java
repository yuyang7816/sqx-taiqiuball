package com.sqx.modules.activity.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.activity.entity.Activity;
import com.sqx.modules.activity.service.ActivityApplyService;
import com.sqx.modules.activity.service.ActivityService;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.apply.entity.Apply;
import com.sqx.modules.apply.service.ApplyService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@Api(value = "管理端-活动", tags = {"管理端-活动"})
@RequestMapping(value = "/activity")
public class ActivityController {

    @Autowired
    private ActivityService activityService;
    @Autowired
    private ActivityApplyService activityApplyService;

    @PostMapping("/insertActivity")
    @ApiOperation("发布赛事")
    public Result insertActivity(@RequestBody Activity activity){
        activity.setStatus(1);
        activity.setStageType(0);
        activity.setCreateTime(DateUtils.format(new Date()));
        if (activity.getAdvanceNum() <= 0 || (activity.getAdvanceNum() & (activity.getAdvanceNum() - 1)) != 0) {
            return Result.error("仅支持4/8/16/32等2的整数次幂强数！");
        }
        activityService.save(activity);
        return Result.success();
    }

    @PostMapping("/updateActivity")
    @ApiOperation("修改赛事")
    public Result updateActivity(@RequestBody Activity activity){
        activityService.updateById(activity);
        return Result.success();
    }

    @PostMapping("/startActivity")
    @ApiOperation("开始赛事")
    public Result startActivity(Long activityId){
        activityService.startActivity(activityId);
        return Result.success();
    }

    @PostMapping("/startActivity2")
    @ApiOperation("开始赛事（正赛）")
    public Result startActivity2(Long activityId){
        activityService.startActivity2(activityId);
        return Result.success();
    }

    @PostMapping("/cancelActivity")
    @ApiOperation("取消赛事")
    public Result cancelActivity(Long activityId){
        return activityService.cancelActivity(activityId, null,1);
    }

    @PostMapping("/closeActivity")
    @ApiOperation("结束赛事")
    public Result closeActivity(Long activityId){
        return activityService.closeActivity(activityId, null,1);
    }

    @PostMapping("/deleteActivity")
    @ApiOperation("删除赛事")
    public Result deleteActivity(Long activityId){
        activityService.removeById(activityId);
        return Result.success();
    }

    @GetMapping("/selectActivityList")
    @ApiOperation("查询赛事列表")
    public Result selectActivityList(Integer page,Integer limit,String activityName,Integer status,String city,String userName,
                                     String phone,Long userId,Long refereesUserId){
        return Result.success().put("data",new PageUtils(activityService.selectActivityList(page, limit, activityName, status, city,
                userName, phone,userId,refereesUserId)));
    }

    @GetMapping("/selectActivityDetails")
    @ApiOperation("查询赛事详情")
    public Result selectActivityDetails(Long activityId){
        return Result.success().put("data",activityService.selectActivityDetails(activityId));
    }

    @GetMapping("/selectShopData")
    @ApiOperation("商家数据统计")
    public Result selectShopData(Long userId){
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

    @GetMapping("/selectActivityCountStatisticsByTime")
    @ApiOperation("赛事统计")
    public Result selectActivityCountStatisticsByTime(String startTime,String endTime){
        List<Integer> activityCountList=new ArrayList<>();
        List<String> year=new ArrayList<>();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Calendar calendar=Calendar.getInstance();
        Date parse = null;
        try {
            parse = simpleDateFormat.parse(startTime);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        calendar.setTime(parse);
        while (true){
            String dateTime = simpleDateFormat.format(calendar.getTime());
            int i = activityService.queryActivityCount(1, dateTime);
            activityCountList.add(i);
            year.add(dateTime);
            if(dateTime.equals(endTime)){
                break;
            }
            calendar.add(Calendar.DATE,1);
        }
        Map<String,Object> result=new HashMap<>();
        result.put("activityCountList",activityCountList);
        result.put("year",year);
        return Result.success().put("data",result);
    }

}
