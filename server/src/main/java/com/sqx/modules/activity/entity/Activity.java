package com.sqx.modules.activity.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sqx.modules.app.entity.UserEntity;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * @description activity
 * @author fang
 * @date 2026-01-23
 */
@Data
public class Activity implements Serializable {

    private static final long serialVersionUID = 1L;


    /**
     * 活动id
     */
    @TableId(type = IdType.AUTO)
    private Long activityId;

    /**
     * 活动名称
     */
    private String activityName;

    /**
     * 封面图
     */
    private String coverImg;

    /**
     * 开始时间
     */
    private String startTime;

    /**
     * 报名截止时间
     */
    private String applyEndTime;

    /**
     * 比赛项目
     */
    private String competitionItem;

    /**
     * 报名费
     */
    private BigDecimal price;

    /**
     * 省
     */
    private String province;

    /**
     * 市
     */
    private String city;

    /**
     * 区
     */
    private String district;

    /**
     * 详细地址
     */
    private String address;

    /**
     * 经度
     */
    private String longitude;

    /**
     * 纬度
     */
    private String latitude;

    /**
     * 赛事说明
     */
    private String explains;

    /**
     * 赛事简介
     */
    private String details;

    /**
     * 状态 1报名中 2比赛中 3已结束 4已取消
     */
    private Integer status;

    /**
     * 赛事阶段 0报名中 1海选赛 2正赛（双败淘汰)
     */
    private Integer stageType;

    /**
     * 海选晋级正赛人数（如16强）
     */
    private Integer advanceNum;

    /**
     * 创建时间
     */
    private String createTime;

    /**
     * 门店id
     */
    private Long tearoomId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 裁判
     */
    private String refereesUserIds;

    @TableField(exist = false)
    private String userName;

    @TableField(exist = false)
    private String phone;

    @TableField(exist = false)
    private Integer activityApplyCount;

    @TableField(exist = false)
    private List<ActivityApply> activityApplieList;

    @TableField(exist = false)
    private List<UserEntity> refereesUserIdList;

    public Activity() {}
}
