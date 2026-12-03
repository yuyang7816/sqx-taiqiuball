package com.sqx.modules.activity.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @description activity_pk
 * @author fang
 * @date 2026-01-29
 */
@Data
public class ActivityPk implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    /**
     * 比赛pkid
     */
    private Long activityPkId;

    /**
     * 比赛活动id
     */
    private Long activityId;

    /**
     * 选手1id
     */
    private Long activityApply1Id;

    /**
     * 选手2id
     */
    private Long activityApply2Id;

    /**
     * 胜者id
     */
    private Long winnerId;

    /**
     * 败者id
     */
    private Long loserId;

    /**
     * 选手1 赢了几场
     */
    private Integer activityApply1IdCount;

    /**
     * 选手2 赢了几场
     */
    private Integer activityApply2IdCount;

    /**
     * 比赛信息 (谁赢,时间)
     */
    private String pkDetails;

    /**
     * 比赛时间
     */
    private String matchTime;

    /**
     * 状态 1待开始 2进行中 3已结束
     */
    private Integer status;

    /**
     * 比赛序号
     */
    private Integer roundNum;

    /**
     * 当前轮次
     */
    private Integer pkNum;

    /**
     * 创建时间
     */
    private String createTime;

    /**
     * 对战类型 0海选赛（单败） 1正赛（双败淘汰)
     */
    private Integer pkType;

    /**
     * 正赛类型  1胜者组 2败者组 3最终组
     */
    private Integer isBracket;

    /**
     * 比赛局数
     */
    private Integer matchResult;

    /**
     * 比赛名称
     */
    private String matchName;

    @TableField(exist = false)
    private String applyName;

    @TableField(exist = false)
    private String applyPhone;

    @TableField(exist = false)
    private String applyAvatar;

    @TableField(exist = false)
    private String applyName2;

    @TableField(exist = false)
    private String applyPhone2;

    @TableField(exist = false)
    private String applyAvatar2;

    public ActivityPk() {}
}
