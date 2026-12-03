package com.sqx.modules.activity.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.activity.entity.ActivityApply;
import com.sqx.modules.activity.entity.ActivityPkConfig;
import com.sqx.modules.activity.service.ActivityApplyService;
import com.sqx.modules.activity.service.ActivityPkConfigService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@RestController
@Api(value = "管理端-赛事pk配置", tags = {"管理端-赛事pk配置"})
@RequestMapping(value = "/activityPkConfig")
public class ActivityPkConfigController {

    @Autowired
    private ActivityPkConfigService activityPkConfigService;

    @PostMapping("/insertActivityPkConfig")
    @ApiOperation("生成赛事配置表")
    public Result insertActivityPkConfig(@RequestBody ActivityPkConfig activityPkConfig){
        activityPkConfig.setCreateTime(DateUtils.format(new Date()));
        activityPkConfigService.save(activityPkConfig);
        return Result.success();
    }

    @PostMapping("/updateActivityPkConfig")
    @ApiOperation("修改赛事配置表")
    public Result updateActivityPkConfig(@RequestBody ActivityPkConfig activityPkConfig){
        activityPkConfigService.updateById(activityPkConfig);
        return Result.success();
    }

    @PostMapping("/deleteActivityPkConfig")
    @ApiOperation("删除赛事配置表")
    public Result deleteActivityPkConfig(Long activityPkConfigId){
        activityPkConfigService.removeById(activityPkConfigId);
        return Result.success();
    }

    @GetMapping("/selectActivityPkConfigList")
    @ApiOperation("查询赛事配置列表")
    public Result selectActivityPkConfigList(Integer page,Integer limit,String activityPkConfigName,Integer advanceNum,Integer pkNum){
        return Result.success().put("data",new PageUtils(activityPkConfigService.page(new Page<>(page,limit),
                new QueryWrapper<ActivityPkConfig>().eq(StringUtils.isNotBlank(activityPkConfigName),"activity_pk_config_name",activityPkConfigName)
                        .eq(pkNum!=null,"pk_num",pkNum)
                        .eq(advanceNum!=null,"advance_num",advanceNum).orderByDesc("create_time"))));
    }

    @GetMapping("/selectActivityPkConfigName")
    @ApiOperation("查询赛事配置名称")
    public Result selectActivityPkConfigName(){
        return Result.success().put("data",activityPkConfigService.selectActivityPkConfigName());
    }

}
