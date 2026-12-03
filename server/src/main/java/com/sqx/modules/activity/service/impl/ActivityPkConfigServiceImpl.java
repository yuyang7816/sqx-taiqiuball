package com.sqx.modules.activity.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.modules.activity.dao.ActivityPkConfigDao;
import com.sqx.modules.activity.entity.ActivityPkConfig;
import com.sqx.modules.activity.service.ActivityPkConfigService;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Service
public class ActivityPkConfigServiceImpl extends ServiceImpl<ActivityPkConfigDao, ActivityPkConfig> implements ActivityPkConfigService {

    @Override
    public List<ActivityPkConfig> selectActivityPkConfigName(){
        return baseMapper.selectActivityPkConfigName();
    }

}
