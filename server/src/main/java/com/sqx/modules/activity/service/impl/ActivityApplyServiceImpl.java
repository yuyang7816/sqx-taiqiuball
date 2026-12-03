package com.sqx.modules.activity.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.activity.dao.ActivityApplyDao;
import com.sqx.modules.activity.entity.Activity;
import com.sqx.modules.activity.entity.ActivityApply;
import com.sqx.modules.activity.entity.ActivityPk;
import com.sqx.modules.activity.service.ActivityApplyService;
import com.sqx.modules.activity.service.ActivityPkService;
import com.sqx.modules.activity.service.ActivityService;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.entity.UserMoney;
import com.sqx.modules.app.entity.UserMoneyDetails;
import com.sqx.modules.app.service.UserMoneyDetailsService;
import com.sqx.modules.app.service.UserMoneyService;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.pay.controller.app.AliPayController;
import com.sqx.modules.pay.service.WxService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ActivityApplyServiceImpl extends ServiceImpl<ActivityApplyDao, ActivityApply> implements ActivityApplyService {

    @Autowired
    private ActivityService activityService;
    @Autowired
    private UserMoneyService userMoneyService;
    @Autowired
    private UserMoneyDetailsService userMoneyDetailsService;
    @Autowired
    private WxService wxService;
    @Autowired
    private AliPayController aliPayController;
    @Autowired
    private ActivityPkService activityPkService;
    @Autowired
    private UserService userService;
    @Autowired
    private CommonInfoService commonInfoService;

    @Override
    public Result insertActivityApply(ActivityApply activityApply){
        Integer i = baseMapper.selectCount(new QueryWrapper<ActivityApply>().eq("user_id",activityApply.getUserId()).eq("activity_id", activityApply.getActivityId()).in("status", 2, 3));
        if(i>0){
            return Result.error("当前赛事你正在参赛中！");
        }
        Activity activity = activityService.getById(activityApply.getActivityId());
        activityApply.setPayMoney(activity.getPrice());
        UserEntity userEntity = userService.getById(activityApply.getUserId());
        activityApply.setApplyAvatar(userEntity.getAvatar());
        activityApply.setStatus(1);
        activityApply.setMatchStatus(1);
        activityApply.setRegisterBatch(1);
        activityApply.setCreateTime(DateUtils.format(new Date()));
        baseMapper.insert(activityApply);
        return Result.success().put("data",activityApply);
    }

    @Override
    public Result shopInsertActivityApply(ActivityApply activityApply){
        Activity activity = activityService.getById(activityApply.getActivityId());
        activityApply.setPayMoney(activity.getPrice());
        activityApply.setPayWay(4);
        if(activity.getStatus()==1){
            activityApply.setStatus(2);
            activityApply.setMatchStatus(2);
        }else if(activity.getStatus()==2){
            activityApply.setStatus(3);
            //赛事阶段 0报名中 1海选赛 2正赛（双败淘汰)
            if(activity.getStageType()==1){
                //比赛详细状态 1 待付款 2 已报名（待参赛） 3 海选赛中 4 正赛中 5 已淘汰 6 已结束 7 已取消
                activityApply.setMatchStatus(3);
            }else{
                activityApply.setMatchStatus(4);
            }
        }
        activityApply.setCreateTime(DateUtils.format(new Date()));
        activityApply.setPayTime(activityApply.getCreateTime());
        //查询之前是否 报名过
        Integer i = baseMapper.selectCount(new QueryWrapper<ActivityApply>()
                .eq("activity_id", activity.getActivityId()).in("status", 3, 4));
        activityApply.setIsReregister(i);
        baseMapper.insert(activityApply);
        return Result.success().put("data",activityApply);
    }


    @Override
    public Result payActivityApply(Long activityApplyId){
        ActivityApply activityApply = baseMapper.selectById(activityApplyId);
        if(activityApply.getStatus()!=1){
            return Result.error("请刷新后重试！");
        }
        if(activityApply.getPayMoney().doubleValue()>0){
            return Result.error("请先支付！");
        }
        Integer i = baseMapper.selectCount(new QueryWrapper<ActivityApply>().eq("user_id",activityApply.getUserId()).eq("activity_id", activityApply.getActivityId()).in("status", 2, 3));
        if(i>0){
            return Result.error("当前赛事你正在参赛中！");
        }
//        UserMoney userMoney = userMoneyService.selectUserMoneyByUserId(activityApply.getUserId());
//        if(userMoney.getMoney().doubleValue()<activityApply.getPayMoney().doubleValue()){
//            return Result.error("账户余额不足！");
//        }
        activityApply.setOrdersNo(getGeneralOrder());
        Activity activity = activityService.getById(activityApply.getActivityId());
//        userMoneyService.updateMoney(2,activityApply.getUserId(),activityApply.getPayMoney().doubleValue());
        UserMoneyDetails userMoneyDetails=new UserMoneyDetails();
        userMoneyDetails.setMoney(activityApply.getPayMoney());
        userMoneyDetails.setUserId(activityApply.getUserId());
        userMoneyDetails.setContent("支付金额："+activityApply.getPayMoney());
        userMoneyDetails.setTitle("支付比赛报名："+activity.getActivityName()+"，订单号："+activityApply.getOrdersNo());
        userMoneyDetails.setType(2);
        userMoneyDetails.setCreateTime(DateUtils.format(new Date()));
        userMoneyDetailsService.save(userMoneyDetails);
        activityApply.setMatchStatus(2);
        activityApply.setStatus(2);
        activityApply.setPayWay(3);
        activityApply.setPayTime(DateUtils.format(new Date()));
        baseMapper.updateById(activityApply);
        return Result.success();
    }

    @Override
    public Result cancelActivityApply(Long activityApplyId){
        ActivityApply activityApply = baseMapper.selectById(activityApplyId);
        if(activityApply.getStatus()==5){
            return Result.error("请刷新后重试！");
        }
        if(activityApply.getStatus()==1){
            activityApply.setStatus(5);
            baseMapper.updateById(activityApply);
            return Result.success();
        }else if(activityApply.getStatus()==2){
            if(activityApply.getPayWay()==1){
                wxService.refund(activityApply.getOrdersNo(),activityApply.getPayMoney(),activityApply.getPayMoney());
            }else if(activityApply.getPayWay()==2){
                aliPayController.alipayRefund(activityApply.getOrdersNo(),activityApply.getPayMoney());
            }else if(activityApply.getPayWay()==3){
                userMoneyService.updateMoney(1,activityApply.getUserId(),activityApply.getPayMoney().doubleValue());
            }
            Activity activity = activityService.getById(activityApply.getActivityId());
            UserMoneyDetails userMoneyDetails=new UserMoneyDetails();
            userMoneyDetails.setMoney(activityApply.getPayMoney());
            userMoneyDetails.setUserId(activityApply.getUserId());
            userMoneyDetails.setContent("原路退还金额："+activityApply.getPayMoney());
            userMoneyDetails.setTitle("退款比赛报名："+activity.getActivityName());
            userMoneyDetails.setType(1);
            userMoneyDetails.setCreateTime(DateUtils.format(new Date()));
            userMoneyDetailsService.save(userMoneyDetails);
            activityApply.setStatus(5);
            baseMapper.updateById(activityApply);
            return Result.success();
        }
        return Result.error("比赛已经开始不可退款！");
    }


    @Override
    public IPage<ActivityApply> selectActivityApplyList(Integer page,Integer limit,Long activityId, String applyName, String applyPhone, Integer status,
                                                        String userName, String phone,Long userId,Long registerBatch,String search, Integer noPk,
                                                        String roundNumStr,String activityName){
        List<Integer> roundNums =null;
        if(StringUtils.isNotEmpty(roundNumStr)){
            roundNums = Arrays.stream(roundNumStr.split(",")) // 分割字符串为字符串数组，转为流
                    .map(Integer::valueOf) // 将每个字符串元素转为 Integer 类型
                    .collect(Collectors.toList());
        }
        IPage<ActivityApply> activityApplyIPage = baseMapper.selectActivityApplyList(new Page<>(page, limit), activityId, applyName, applyPhone,
                status, userName, phone, userId, registerBatch,search,noPk,roundNums,activityName);
        for(ActivityApply activityApply:activityApplyIPage.getRecords()){
            //如果是参赛中  查询是否有需要参加的比赛
            if(activityApply.getStatus()==3){
                activityApply.setActivityPk(activityPkService.selectActivityPkLimit1ByActivityApplyId(activityApply.getActivityApplyId(),activityApply.getActivityId()));
                ActivityPk activityPk = activityPkService.getOne(new QueryWrapper<ActivityPk>()
                        .eq("activity_id", activityApply.getActivityId()).in("status", 1, 2).last(" order by round_num asc limit 1"));
                if(activityPk!=null){
                    activityApply.setRoundNum(activityPk.getRoundNum());
                }
            }
            activityApply.setActivity(activityService.getById(activityApply.getActivityId()));
        }
        return activityApplyIPage;
    }

    @Override
    public ActivityApply selectActivityApplyDetails(Long activityApplyId){
        ActivityApply activityApply = baseMapper.selectById(activityApplyId);
        //如果是参赛中  查询是否有需要参加的比赛
        if(activityApply.getStatus()==3){
            activityApply.setActivityPk(activityPkService.selectActivityPkLimit1ByActivityApplyId(activityApply.getActivityApplyId(),activityApply.getActivityId()));
            ActivityPk activityPk = activityPkService.getOne(new QueryWrapper<ActivityPk>()
                    .eq("activity_id", activityApply.getActivityId()).in("status", 1, 2).last(" order by round_num asc limit 1"));
            if(activityPk!=null){
                activityApply.setRoundNum(activityPk.getRoundNum());
            }
        }
        activityApply.setActivity(activityService.getById(activityApply.getActivityId()));
        return activityApply;
    }

    @Override
    public IPage<Map<String,String>> selectActivityApplyRoundList(Integer page,Integer limit, Long activityId){
        return baseMapper.selectActivityApplyRoundList(new Page<>(page,limit), activityId);
    }

    public String getGeneralOrder() {
        Date date = new Date();
        String newString = String.format("%0" + 4 + "d", (int) ((Math.random() * 9 + 1) * 1000));
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        String format = sdf.format(date);
        return format + newString;
    }

    @Override
    public Integer selectActivityApplyCountByUserId(Long userId){
        return baseMapper.selectActivityApplyCountByUserId(userId);
    }

    @Override
    public Double selectActivityApplyMoneyByUserId(Long userId){
        return baseMapper.selectActivityApplyMoneyByUserId(userId);
    }

    @Override
    public ActivityApply selectNewActivityApply(Long activityId){
        return baseMapper.selectOne(new QueryWrapper<ActivityApply>().eq("activity_id", activityId).last(" order by register_batch desc limit 1"));
    }

    @Scheduled(cron = "0 */1 * * * ?")
    public void closeOrders(){
        //超时订单未支付 改为取消
        String time = commonInfoService.findOne(826).getValue();
        List<ActivityApply> activityApplyList = baseMapper.selectCloseActivityApplyList(time);
        for (ActivityApply activityApply:activityApplyList){
            try{

                activityApply.setStatus(5);
                baseMapper.updateById(activityApply);
            }catch (Exception e){
                e.getMessage();
                log.info("释放订单出错："+e.getMessage(),e);
            }
        }
    }

}
