package com.sqx.modules.activity.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;


/**
 * @description activity_pk_config
 * @author fang
 * @date 2026-02-06
 */
@Data
public class ActivityPkConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    /**
     * 赛事晋级配置
     */
    private Long activityPkConfigId;

    /**
     * 配置名称
     */
    private String activityPkConfigName;

    /**
     * 选手数量 比如 8、16
     */
    private Integer advanceNum;

    /**
     * 比赛场次 列如 9 10
     */
    private Integer roundNum;

    /**
     * 选手1来源场次
     */
    private Integer activityRound1Num;

    /**
     * 1胜者 2败者
     */
    private Integer round1Type;

    /**
     * 选手2来源场次
     */
    private Integer activityRound2Num;

    /**
     * 1胜者 2败者
     */
    private Integer round2Type;

    /**
     * 当前场次 1胜者组 2败者组 3决赛组
     */
    private Integer isBracket;

    /**
     * 当前轮次
     */
    private Integer pkNum;

    /**
     * 创建时间
     */
    private String createTime;

    public ActivityPkConfig() {}
}
