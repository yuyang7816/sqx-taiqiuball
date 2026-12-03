package com.sqx.modules.activity.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.activity.entity.ActivityApply;
import com.sqx.modules.activity.entity.ActivityPkConfig;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;


@Mapper
public interface ActivityPkConfigDao extends BaseMapper<ActivityPkConfig> {


    List<ActivityPkConfig> selectActivityPkConfigName();

}
