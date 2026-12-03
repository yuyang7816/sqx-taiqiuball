package com.sqx.modules.activity.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.activity.entity.ActivityPkConfig;

import java.util.List;

public interface ActivityPkConfigService extends IService<ActivityPkConfig> {

    List<ActivityPkConfig> selectActivityPkConfigName();

}
