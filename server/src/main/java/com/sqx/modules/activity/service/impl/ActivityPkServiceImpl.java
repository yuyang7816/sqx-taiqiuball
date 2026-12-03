package com.sqx.modules.activity.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.activity.dao.ActivityPkConfigDao;
import com.sqx.modules.activity.dao.ActivityPkDao;
import com.sqx.modules.activity.entity.Activity;
import com.sqx.modules.activity.entity.ActivityApply;
import com.sqx.modules.activity.entity.ActivityPk;
import com.sqx.modules.activity.entity.ActivityPkConfig;
import com.sqx.modules.activity.service.ActivityApplyService;
import com.sqx.modules.activity.service.ActivityPkConfigService;
import com.sqx.modules.activity.service.ActivityPkService;
import com.sqx.modules.activity.service.ActivityService;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.common.service.CommonInfoService;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;


@Service
public class ActivityPkServiceImpl extends ServiceImpl<ActivityPkDao, ActivityPk> implements ActivityPkService {

    @Autowired
    private ActivityService activityService;
    @Autowired
    private ActivityApplyService activityApplyService;
    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private ActivityPkConfigService activityPkConfigService;

    @Override
    public Result insertActivityPk(ActivityPk activityPk){
        Integer pkType=0;
        ActivityPk activityPk1 = baseMapper.selectOne(new QueryWrapper<ActivityPk>()
                .eq("activity_id", activityPk.getActivityId()).eq("pk_type", pkType).last(" order by round_num desc limit 1"));
        if(activityPk1!=null){
            activityPk.setRoundNum(activityPk1.getRoundNum()+1);
        }else{
            activityPk.setRoundNum(1);
        }
        activityPk.setPkType(0);
        activityPk.setStatus(1);
        activityPk.setPkType(pkType);
        activityPk.setActivityApply1IdCount(0);
        activityPk.setActivityApply2IdCount(0);
        activityPk.setCreateTime(DateUtils.format(new Date()));
        baseMapper.insert(activityPk);
        return Result.success();
    }

    @Override
    public Result insertActivityPkList(String activityApplyIds,Integer matchResult,String matchName){
        String[]  activityApplyIdList= activityApplyIds.split(",");
        ActivityApply activityApply = activityApplyService.getById(Long.parseLong(activityApplyIdList[0]));
        Activity activity = activityService.getById(activityApply.getActivityId());
        Integer pkType=0;
        ActivityPk activityPk1 = baseMapper.selectOne(new QueryWrapper<ActivityPk>()
                .eq("activity_id", activity.getActivityId()).eq("pk_type", pkType).last(" order by round_num desc limit 1"));
        Integer roundNum=1;
        if(activityPk1!=null){
            roundNum=activityPk1.getRoundNum()+1;
        }

        if(matchResult==null){
            matchResult = Integer.parseInt(commonInfoService.findOne(1171).getValue());
        }
        if(StringUtils.isEmpty(matchName)){
            matchName = commonInfoService.findOne(1172).getValue();
        }

        String dateTime = DateUtils.format(new Date());
        List<ActivityPk> activityPkList = new ArrayList<>();
        for (int i = 0; i < activityApplyIdList.length; i += 2) {
            ActivityPk activityPk = new ActivityPk();

            activityPk.setActivityApply1Id(Long.parseLong(activityApplyIdList[i]));
            // 给选手2赋值（仅当存在下一个元素时，避免数组越界）
            if (i + 1 < activityApplyIdList.length) {
                activityPk.setActivityApply2Id(Long.parseLong(activityApplyIdList[i + 1]));
            }
            activityPk.setActivityId(activity.getActivityId());
            activityPk.setRoundNum(roundNum);
            activityPk.setPkType(0);
            activityPk.setStatus(1);
            activityPk.setCreateTime(dateTime);
            activityPk.setMatchResult(matchResult);
            activityPk.setMatchName(matchName);
            //如果是一个人 则直接判胜利
            if(activityPk.getActivityApply2Id()==null){
                activityPk.setStatus(3);
                activityPk.setWinnerId(activityPk.getActivityApply1Id());
            }
            activityPk.setActivityApply1IdCount(0);
            activityPk.setActivityApply2IdCount(0);
            roundNum++;
            // 4. 将创建好的对象加入列表
            activityPkList.add(activityPk);
        }
        saveBatch(activityPkList);
        return Result.success();
    }


    @Override
    public Result updateActivityPk(ActivityPk activityPk){
        baseMapper.updateById(activityPk);
        return Result.success();
    }

    @Override
    public Result updateActivityPkDetails(Long activityPkId,Long winnerId){
        // 1. 查询当前PK场次，判空防护
        ActivityPk activityPk = baseMapper.selectById(activityPkId);
        if (activityPk == null) {
            return Result.error("比赛场次不存在");
        }

        String nowTime = DateUtils.format(new Date());
        Long activityId = activityPk.getActivityId();
        Integer currentPkNum = activityPk.getPkNum(); // 当前轮次
        Integer matchResult = activityPk.getMatchResult(); // 赛制局数（如3局2胜）
        int winThreshold = (matchResult + 1) / 2; // 赛点阈值（如2胜）

        // 2. 拼接PK详情
        if (StringUtils.isNotEmpty(activityPk.getPkDetails())) {
            activityPk.setPkDetails(activityPk.getPkDetails() + ";" + winnerId + "," + nowTime);
        } else {
            activityPk.setPkDetails(winnerId + "," + nowTime);
        }

        // 3. 统计选手胜场数
        Long apply1Id = activityPk.getActivityApply1Id();
        Long apply2Id = activityPk.getActivityApply2Id();
        if (winnerId.equals(apply1Id)) {
            activityPk.setActivityApply1IdCount(activityPk.getActivityApply1IdCount() + 1);
        } else if (winnerId.equals(apply2Id)) {
            activityPk.setActivityApply2IdCount(activityPk.getActivityApply2IdCount() + 1);
        }

        // 4. 判断是否打满赛点，更新比赛最终状态/胜者/败者
        if (activityPk.getActivityApply1IdCount() >= winThreshold) {
            activityPk.setWinnerId(apply1Id);
            activityPk.setLoserId(apply2Id);
            activityPk.setStatus(3); // 3=比赛结束
        } else if (activityPk.getActivityApply2IdCount() >= winThreshold) {
            activityPk.setWinnerId(apply2Id);
            activityPk.setLoserId(apply1Id);
            activityPk.setStatus(3); // 3=比赛结束
        }
        baseMapper.updateById(activityPk);

        // 5. 仅当本场比赛结束后，执行后续逻辑（淘汰判断+轮次检查+下一轮生成）
        if(activityPk.getStatus()==3){
            //pk结束
            if(activityPk.getPkType()==0){
                //海选赛
                ActivityApply activityApplyLoser = activityApplyService.getById(activityPk.getLoserId());
                activityApplyLoser.setMatchStatus(5);
                activityApplyLoser.setStatus(4);
                activityApplyService.updateById(activityApplyLoser);
            }else{
                //正赛
                //双败淘汰机制  查询他失败了几次
                Long loserId = activityPk.getLoserId();
                Integer totalLoseCount = baseMapper.selectCount(
                        new QueryWrapper<ActivityPk>()
                                .eq("activity_id", activityId) // 按赛事ID统计，非场次ID
                                .eq("loser_id", loserId)
                                .eq("status", 3)
                                .eq("pk_type", 1) // 仅统计正赛败场
                );
                // 败场≥2则淘汰选手
                if (totalLoseCount >= 2) {
                    ActivityApply activityApplyLoser = activityApplyService.getById(loserId);
                    activityApplyLoser.setMatchStatus(5);
                    activityApplyLoser.setStatus(4);
                    activityApplyService.updateById(activityApplyLoser);
                }

                // 6. 检查【当前轮次是否所有正赛都已结束】（无待打/进行中比赛）
                Integer unFinishCount = baseMapper.selectCount(
                        new QueryWrapper<ActivityPk>()
                                .eq("activity_id", activityId)
                                .eq("pk_num", currentPkNum)
                                .eq("pk_type", 1)
                                .in("status", 1, 2) // 1=未开始，2=进行中
                );
                if (unFinishCount == 0) {


                    Activity activity = activityService.getById(activityPk.getActivityId());

                    //获取配置 最大的比赛序号
                    ActivityPkConfig activityPkConfig = activityPkConfigService.getOne(new QueryWrapper<ActivityPkConfig>()
                            .eq("advance_num", activity.getAdvanceNum()).last(" order by round_num desc limit 1"));

                    //获取最大的比赛序号
                    ActivityPk activityPk1 = baseMapper.selectOne(
                            new QueryWrapper<ActivityPk>()
                                    .eq("activity_id", activityId)
                                    .eq("pk_type", 1)
                                    .eq("status", 3).last(" order by round_num desc limit 1")
                    );
                    Integer sysMatchResult = Integer.parseInt(commonInfoService.findOne(1171).getValue());
                    String sysMatchName = commonInfoService.findOne(1172).getValue();
                    String createTime = DateUtils.format(new Date());

                    //如果小于 则代表比赛还未结束 继续进行pk
                    if(activityPk1.getRoundNum()<activityPkConfig.getRoundNum()){
                        while (true){
                            //获取上一轮的所有选手
                            List<ActivityPk> lastRoundPkList = baseMapper.selectList(
                                    new QueryWrapper<ActivityPk>()
                                            .eq("activity_id", activityId)
                                            .eq("pk_type", 1)
                                            .eq("status", 3)
                            );
                            //存到map中方便查询
                            Map<Integer, ActivityPk> lastRoundPkMap = new HashMap<Integer, ActivityPk>();
                            if (lastRoundPkList != null && !lastRoundPkList.isEmpty()) {
                                for (ActivityPk pk : lastRoundPkList) {
                                    lastRoundPkMap.put(pk.getRoundNum(), pk);
                                }
                            }
                            //查询下一轮的比赛序号
                            List<ActivityPkConfig> activityPkConfigList = activityPkConfigService.list(new QueryWrapper<ActivityPkConfig>()
                                    .eq("advance_num", activity.getAdvanceNum()).eq("pk_num", currentPkNum+1).orderByAsc("round_num"));


                            List<ActivityPk> nextRoundPkList = new ArrayList<ActivityPk>();

                            //生成比赛
                            for (ActivityPkConfig activityPkConfig1:activityPkConfigList){
                                //获取选手1
                                ActivityPk activityPk11 = lastRoundPkMap.get(activityPkConfig1.getActivityRound1Num());
                                //获取选手2
                                ActivityPk activityPk22 = lastRoundPkMap.get(activityPkConfig1.getActivityRound2Num());
                                ActivityPk activityPk2 = new ActivityPk();
                                activityPk2.setActivityId(activityId);
                                if(activityPk11!=null){
                                    if(activityPkConfig1.getRound1Type()==1){
                                        activityPk2.setActivityApply1Id(activityPk11.getWinnerId());
                                    }else{
                                        activityPk2.setActivityApply1Id(activityPk11.getLoserId());
                                    }
                                }
                                if(activityPk22!=null){
                                    if(activityPkConfig1.getRound2Type()==1){
                                        activityPk2.setActivityApply2Id(activityPk22.getWinnerId());
                                    }else{
                                        activityPk2.setActivityApply2Id(activityPk22.getLoserId());
                                    }
                                }

                                activityPk2.setStatus(1);
                                activityPk2.setPkType(1);
                                activityPk2.setRoundNum(activityPkConfig1.getRoundNum());
                                activityPk2.setPkNum(activityPkConfig1.getPkNum());
                                activityPk2.setCreateTime(createTime);
                                activityPk2.setMatchResult(sysMatchResult);
                                activityPk2.setMatchName(sysMatchName);
                                activityPk2.setIsBracket(activityPkConfig1.getIsBracket()); // 1=胜者组
                                activityPk2.setActivityApply1IdCount(0);
                                activityPk2.setActivityApply2IdCount(0);
                                // 轮空处理 【优化】：补充败者ID，保证数据完整性
                                if (activityPk2.getActivityApply1Id() == null || activityPk2.getActivityApply2Id()==null) {
                                    if (activityPk2.getActivityApply1Id() != null){
                                        activityPk2.setWinnerId(activityPk2.getActivityApply1Id());
                                    }else if (activityPk2.getActivityApply2Id()!=null) {
                                        activityPk2.setWinnerId(activityPk2.getActivityApply2Id());
                                    }
                                    activityPk2.setStatus(3);
                                    activityPk2.setLoserId(null); // 轮空无败者
                                }
                                nextRoundPkList.add(activityPk2);
                            }
                            // 批量保存下一轮比赛
                            saveBatch(nextRoundPkList);

                            //保存完成值之后 需要保证当前轮次 有正在进行中的比赛 如果都是轮空 那就直接生成下一轮
                            Integer newUnFinishCount = baseMapper.selectCount(
                                    new QueryWrapper<ActivityPk>()
                                            .eq("activity_id", activityId)
                                            .eq("pk_type", 1)
                                            .in("status", 1, 2)
                            );
                            if(newUnFinishCount>0){
                                break;
                            }
                            //获取配置 最大的比赛序号
                            ActivityPkConfig activityPkConfig1 = activityPkConfigService.getOne(new QueryWrapper<ActivityPkConfig>()
                                    .eq("advance_num", activity.getAdvanceNum()).last(" order by round_num desc limit 1"));

                            //获取最大的比赛序号
                            ActivityPk activityPk11 = baseMapper.selectOne(
                                    new QueryWrapper<ActivityPk>()
                                            .eq("activity_id", activityId)
                                            .eq("pk_type", 1)
                                            .eq("status", 3).last(" order by round_num desc limit 1")
                            );
                            if(activityPk11.getRoundNum()>=activityPkConfig1.getRoundNum()){
                                //当前已经生成到最大轮次  不用再生成
                                break;
                            }

                            currentPkNum++;
                        }




                    }else{
                        //比赛结束
                        Integer allUnFinishCount = baseMapper.selectCount(
                                new QueryWrapper<ActivityPk>()
                                        .eq("activity_id", activityId)
                                        .eq("pk_type", 1)
                                        .in("status", 1, 2)
                        );
                        if (allUnFinishCount == 0) {
                            activity.setStatus(3); // 赛事结束
                            activityService.updateById(activity);
                            // 更新所有参赛选手状态
                            activityApplyService.update(null, Wrappers.<ActivityApply>lambdaUpdate()
                                    .set(ActivityApply::getStatus, 4)
                                    .set(ActivityApply::getMatchStatus, 6)
                                    .eq(ActivityApply::getActivityId, activityId)
                                    .eq(ActivityApply::getStatus, 3)
                            );
                        }
                    }
                }
            }

        }

        return Result.success();
    }

    @Override
    public IPage<ActivityPk> selectActivityPkList(Integer page,Integer limit,Long activityId,Long activityApplyId,Integer status,
                                                  String applyName,String applyPhone, String matchName,String search,Long userId){
        return baseMapper.selectActivityPkList(new Page<>(page,limit), activityId, activityApplyId, status, applyName, applyPhone, matchName, search,userId);
    }

    @Override
    public ActivityPk selectActivityPkLimit1ByActivityApplyId(Long activityApplyId,Long activityId){
        return baseMapper.selectActivityPkLimit1ByActivityApplyId(activityApplyId, activityId);
    }

    @Override
    public Result selectActivityPkBracketList(Long activityId) {
        Activity activity = activityService.getById(activityId);
        int nStrong = activity.getAdvanceNum();

        // 初始化分组Map
        Map<String, List<ActivityPk>> winnersBracket = new HashMap<>();
        Map<String, List<ActivityPk>> losersBracket = new HashMap<>();
        Map<String, List<ActivityPk>> finalBracket = new HashMap<>();

        // 查询并过滤数据
        List<ActivityPk> winnersList = baseMapper.selectActivityPkBracketList(activityId, 1);
        List<ActivityPk> realWinnersList = winnersList.stream().filter(pk -> pk.getIsBracket() == 1).collect(Collectors.toList());
        List<ActivityPk> realLosersList = winnersList.stream().filter(pk -> pk.getIsBracket() == 2).collect(Collectors.toList());
        List<ActivityPk> realFinalList = winnersList.stream().filter(pk -> pk.getIsBracket() != 1 && pk.getIsBracket() != 2).collect(Collectors.toList());

        // 处理分组
        processAndRemapBracket(realWinnersList, winnersBracket);
        processAndRemapBracket(realLosersList, losersBracket);
        processAndRemapBracket(realFinalList, finalBracket);

        //适配所有强数的轮次
        int winnerRound = getWinnerRound(nStrong);
        int loserRound = getLoserRound(nStrong, winnerRound);
        final int FINAL_ROUND = 1;

        //填充轮次
        completeRounds(winnersBracket, winnerRound, nStrong, "WINNER");
        completeRounds(losersBracket, loserRound, nStrong, "LOSER");
        completeRounds(finalBracket, FINAL_ROUND, nStrong, "FINAL");

        // 6. 封装返回
        Map<String, Map<String, List<ActivityPk>>> result = new HashMap<>();
        result.put("winnersBracket", winnersBracket);
        result.put("losersBracket", losersBracket);
        result.put("finalBracket", finalBracket);
        return Result.success().put("data", result);
    }

    //计算胜者组轮次
    private int getWinnerRound(int nStrong) {
        if ((nStrong & (nStrong - 1)) != 0 || nStrong < 4 || nStrong > 32) {
            throw new IllegalArgumentException("仅支持4/8/16/32强");
        }
        return Integer.numberOfTrailingZeros(nStrong);
    }

    //动态计算败者组轮次
    private int getLoserRound(int nStrong, int winnerRound) {
        return 2 * (winnerRound - 1);
    }

    // 填充轮次+计算场次
    private void completeRounds(Map<String, List<ActivityPk>> bracket, int totalRounds, int nStrong, String groupType) {
        for (int k = 1; k <= totalRounds; k++) {
            String roundName = "round" + k;
            int matchCount = getMatchCount(k, nStrong, groupType, totalRounds);

            List<ActivityPk> matchList = bracket.getOrDefault(roundName, new ArrayList<>());
            // 补空对象到指定场次
            while (matchList.size() < matchCount) {
                ActivityPk emptyPk = new ActivityPk();
                emptyPk.setPkNum(k);
                emptyPk.setIsBracket(getIsBracket(groupType));
                matchList.add(emptyPk);
            }
            bracket.put(roundName, matchList);
        }
    }

    // 场次计算
    private int getMatchCount(int k, int nStrong, String groupType, int totalRounds) {
        switch (groupType) {
            case "WINNER":
                return nStrong / (int) Math.pow(2, k);
            case "LOSER":
                int base = nStrong / 4;
                if (k <= 2) return base;
                if (k <= 4) return base / 2;
                return 1;
            case "FINAL":
                return 1;
            default:
                return 0;
        }
    }

    //获取isBracket值
    private Integer getIsBracket(String groupType) {
        return "WINNER".equals(groupType) ? 1 : ("LOSER".equals(groupType) ? 2 : 0);
    }

    // 处理分组数据
    private void processAndRemapBracket(List<ActivityPk> sourceList, Map<String, List<ActivityPk>> targetBracket) {
        if (sourceList == null || sourceList.isEmpty()) return;
        Map<Integer, List<ActivityPk>> tempGroup = sourceList.stream()
                .collect(Collectors.groupingBy(pk -> pk.getPkNum() == null ? 0 : pk.getPkNum()));
        List<Integer> sortedPkNum = tempGroup.keySet().stream().sorted().collect(Collectors.toList());
        for (int i = 0; i < sortedPkNum.size(); i++) {
            targetBracket.put("round" + (i + 1), tempGroup.get(sortedPkNum.get(i)));
        }
    }

    @Override
    public ActivityPk selectNewActivityPk(Long activityId){
        return baseMapper.selectOne(new QueryWrapper<ActivityPk>().eq("pk_type",0).eq("activity_id", activityId).last(" order by round_num desc limit 1"));
    }



}
