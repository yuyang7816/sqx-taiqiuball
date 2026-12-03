package com.sqx.modules.activity.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.activity.dao.ActivityDao;
import com.sqx.modules.activity.entity.Activity;
import com.sqx.modules.activity.entity.ActivityApply;
import com.sqx.modules.activity.entity.ActivityPk;
import com.sqx.modules.activity.service.ActivityApplyService;
import com.sqx.modules.activity.service.ActivityPkService;
import com.sqx.modules.activity.service.ActivityService;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.entity.UserMoneyDetails;
import com.sqx.modules.app.service.UserMoneyDetailsService;
import com.sqx.modules.app.service.UserMoneyService;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.pay.controller.app.AliPayController;
import com.sqx.modules.pay.service.WxService;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestAttribute;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@Service
public class ActivityServiceImpl extends ServiceImpl<ActivityDao, Activity> implements ActivityService {

    @Autowired
    private ActivityApplyService activityApplyService;
    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private ActivityPkService activityPkService;
    @Autowired
    private WxService wxService;
    @Autowired
    private AliPayController aliPayController;
    @Autowired
    private UserMoneyService userMoneyService;
    @Autowired
    private UserMoneyDetailsService userMoneyDetailsService;
    @Autowired
    private UserService userService;

    @Override
    public IPage<Activity> selectActivityList(Integer page,Integer limit, String activityName, Integer status, String city, String userName,
                                              String phone,Long userId,Long refereesUserId){
        IPage<Activity> activityIPage = baseMapper.selectActivityList(new Page<>(page, limit), activityName, status, city,
                userName, phone,userId,refereesUserId);
        for (Activity activity:activityIPage.getRecords()){
            List<ActivityApply> activityApplieList = activityApplyService.selectActivityApplyList(1, 3,activity.getActivityId(),
                    null, null, 10, null, null,null,null,
                    null,null,null,null).getRecords();
            activity.setActivityApplieList(activityApplieList);
            if(StringUtils.isNotEmpty(activity.getRefereesUserIds())){
                String[] userIds = activity.getRefereesUserIds().split(",");
                activity.setRefereesUserIdList(userService.list(new QueryWrapper<UserEntity>().in("user_id",userIds)));
            }

        }
        return activityIPage;
    }

    @Override
    public Result selectActivityDetails(Long activityId){
        Activity activity = baseMapper.selectActivityDetails(activityId);
        List<ActivityApply> activityApplieList = activityApplyService.selectActivityApplyList(1, 5,activity.getActivityId(),
                null, null, 10, null, null,null,null,null,
                null,null,null).getRecords();
        activity.setActivityApplieList(activityApplieList);
        if(StringUtils.isNotEmpty(activity.getRefereesUserIds())){
            String[] userIds = activity.getRefereesUserIds().split(",");
            activity.setRefereesUserIdList(userService.list(new QueryWrapper<UserEntity>().in("user_id",userIds)));
        }
        return Result.success().put("data",activity);
    }

    @Override
    public Result cancelActivity(Long activityId, Long userId,Integer isAdmin){
        Activity activity = baseMapper.selectById(activityId);
        if(isAdmin==null && !activity.getUserId().equals(userId)){
            return Result.error("非法操作！");
        }
        if(activity.getStatus()!=1){
            return Result.error("活动已经开始");
        }
        activity.setStatus(4);
        baseMapper.updateById(activity);
        List<ActivityApply> activityApplyList = activityApplyService.list(new QueryWrapper<ActivityApply>().eq("activity_id", activity.getActivityId()).eq("status", 2));
        for (ActivityApply activityApply:activityApplyList){
            if(activityApply.getPayWay()==1){
                wxService.refund(activityApply.getOrdersNo(),activityApply.getPayMoney(),activityApply.getPayMoney());
            }else if(activityApply.getPayWay()==2){
                aliPayController.alipayRefund(activityApply.getOrdersNo(),activityApply.getPayMoney());
            }else if(activityApply.getPayWay()==3){
                userMoneyService.updateMoney(1,activityApply.getUserId(),activityApply.getPayMoney().doubleValue());
            }
            UserMoneyDetails userMoneyDetails=new UserMoneyDetails();
            userMoneyDetails.setMoney(activityApply.getPayMoney());
            userMoneyDetails.setUserId(activityApply.getUserId());
            userMoneyDetails.setContent("原路退还金额："+activityApply.getPayMoney());
            userMoneyDetails.setTitle("退款比赛报名："+activity.getActivityName());
            userMoneyDetails.setType(1);
            userMoneyDetails.setCreateTime(DateUtils.format(new Date()));
            userMoneyDetailsService.save(userMoneyDetails);
            activityApply.setStatus(5);
            activityApplyService.updateById(activityApply);
        }
        return Result.success();
    }

    @Override
    public Result closeActivity(Long activityId, Long userId,Integer isAdmin){
        Activity activity = baseMapper.selectById(activityId);
        if(isAdmin==null && !activity.getUserId().equals(userId)){
            return Result.error("非法操作！");
        }
        if(activity.getStatus()!=2){
            return Result.error("刷新重试");
        }
        activity.setStatus(3);
        baseMapper.updateById(activity);
        List<ActivityApply> activityApplyList = activityApplyService.list(new QueryWrapper<ActivityApply>().eq("activity_id", activity.getActivityId()).eq("status", 2));
        for (ActivityApply activityApply:activityApplyList){
            activityApply.setStatus(4);
            activityApplyService.updateById(activityApply);
        }
        return Result.success();
    }

    @Override
    public Result startActivity(Long activityId){
        Activity activity = baseMapper.selectById(activityId);
        if(activity.getStatus()!=1){
            return Result.error("状态异常，刷新后重试！");
        }
        activity.setStatus(2);
        activity.setStageType(1);
        baseMapper.updateById(activity);

        activityApplyService.update(null, Wrappers.<ActivityApply>lambdaUpdate()
                .set(ActivityApply::getStatus,3)
                .set(ActivityApply::getMatchStatus,3)
                .eq(ActivityApply::getActivityId,activityId)
                .eq(ActivityApply::getStatus,2));

        return Result.success();
    }

    @Override
    public Result startActivity2(Long activityId){
        Activity activity = baseMapper.selectById(activityId);
        if(activity.getStatus()!=2){
            return Result.error("状态异常，刷新后重试！");
        }
        int count = activityPkService.count(new QueryWrapper<ActivityPk>().eq("activity_id", activity.getActivityId()).in("status", 1, 2));
        if(count>0){
            return Result.error("还有尚未结束的pk比赛！");
        }
        activity.setStageType(2);
        baseMapper.updateById(activity);

        List<ActivityApply> activityApplyList = activityApplyService.list(new QueryWrapper<ActivityApply>()
                .eq("status", 3).eq("activity_id", activity.getActivityId()));

        Integer roundNum=1;
        Integer pkNum=1;
        String dateTime = DateUtils.format(new Date());
        Integer matchResult = Integer.parseInt(commonInfoService.findOne(1171).getValue());
        String matchName = commonInfoService.findOne(1172).getValue();
        List<ActivityPk> activityPkList1=new ArrayList<>();

        for (int j = 0; j < activityApplyList.size(); j += 2) {
            ActivityPk activityPk1 = new ActivityPk();
            activityPk1.setActivityId(activity.getActivityId());
            activityPk1.setActivityApply1Id(activityApplyList.get(j).getActivityApplyId());
            // 给选手2赋值（仅当存在下一个元素时，避免数组越界）
            if (j + 1 < activityApplyList.size()) {
                activityPk1.setActivityApply2Id(activityApplyList.get(j+1).getActivityApplyId());
            }
            activityPk1.setStatus(1);
            activityPk1.setPkType(1);
            activityPk1.setRoundNum(roundNum);
            activityPk1.setPkNum(pkNum);
            activityPk1.setCreateTime(dateTime);
            activityPk1.setMatchResult(matchResult);
            activityPk1.setMatchName(matchName);
            //如果是一个人 则直接判胜利
            if(activityPk1.getActivityApply2Id()==null){
                activityPk1.setStatus(3);
                activityPk1.setWinnerId(activityPk1.getActivityApply1Id());
            }
            activityPk1.setActivityApply1IdCount(0);
            activityPk1.setActivityApply2IdCount(0);
            activityPk1.setIsBracket(1);
            roundNum++;
            // 4. 将创建好的对象加入列表
            activityPkList1.add(activityPk1);
        }
        activityPkService.saveBatch(activityPkList1);
        return Result.success();
    }

    @Override
    public int queryActivityCount(int type, String date) {
        return baseMapper.queryActivityCount(type, date);
    }

}
