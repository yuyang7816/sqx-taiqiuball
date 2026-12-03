package com.sqx.modules.activity.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @description activity_player_status
 * @author fang
 * @date 2026-01-29
 */
@Data
public class ActivityPlayerStatus implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    /**
     * 选手当前状态id
     */
    private Long activityPlayerStatusId;

    /**
     * 活动id
     */
    private Long activityId;

    /**
     * 选手报名id
     */
    private Long activityApplyId;

    /**
     * 当前所在赛区 1胜部 2败部
     */
    private Integer currentPkType;

    /**
     * 累计失败次数（0=全胜，1=败部，2=淘汰）
     */
    private Integer failCount;

    /**
     * 是否淘汰 0否 1是
     */
    private Integer isEliminated;

    /**
     * 状态更新时间
     */
    private String updateTime;

    /**
     * 当前所在轮次
     */
    private Integer currentRound;

    public ActivityPlayerStatus() {}
}
