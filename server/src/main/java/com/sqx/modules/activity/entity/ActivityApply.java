package com.sqx.modules.activity.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @description activity_apply
 * @author fang
 * @date 2026-01-23
 */
@Data
public class ActivityApply implements Serializable {

    private static final long serialVersionUID = 1L;


    /**
     * 活动报名id
     */
    @TableId(type = IdType.AUTO)
    private Long activityApplyId;

    /**
     * 订单号
     */
    private String ordersNo;

    /**
     * 活动id
     */
    private Long activityId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 姓名
     */
    private String applyName;

    /**
     * 电话
     */
    private String applyPhone;

    /**
     * 头像
     */
    private String applyAvatar;

    /**
     * 支付金额
     */
    private BigDecimal payMoney;

    /**
     * 支付方式 1微信 2支付宝 3零钱 4线下
     */
    private Integer payWay;

    /**
     * 状态 1待付款 2待参赛 3参赛中 4已结束 5已取消
     */
    private Integer status;

    /**
     * 比赛详细状态 1 待付款 2 已报名（待参赛） 3 海选赛中 4 正赛中 5 已淘汰 6 已结束 7 已取消
     */
    private Integer matchStatus;

    /**
     * 创建时间
     */
    private String createTime;

    /**
     * 支付时间
     */
    private String payTime;

    /**
     * 报名批次（1 = 一报，2 = 二报，3 = 三报，支持扩展）
     */
    private Integer registerBatch;

    /**
     * 是否为淘汰后重报（0 = 新报名，1 = 海选赛淘汰后重报）
     */
    private Integer isReregister;


    @TableField(exist = false)
    private String userName;

    @TableField(exist = false)
    private String phone;

    @TableField(exist = false)
    private String avatar;

    @TableField(exist = false)
    private ActivityPk activityPk;

    @TableField(exist = false)
    private Integer roundNum;

    @TableField(exist = false)
    private Activity activity;

    public ActivityApply() {}
}