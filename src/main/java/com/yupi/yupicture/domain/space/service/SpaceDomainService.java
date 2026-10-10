package com.yupi.yupicture.domain.space.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yupi.yupicture.domain.space.entity.Space;
import com.yupi.yupicture.domain.user.entity.User;
import com.yupi.yupicture.interfaces.dto.space.SpaceQueryRequest;

/**
* @author zhonghaoming
* @description 针对表【space(空间)】的数据库操作Service
* @createDate 2025-09-03 00:03:22
*/
public interface SpaceDomainService {
    /**
     * 校验
     *
     * @param space
    public QueryWrapper<Space> getQueryWrapper(SpaceQueryRequest spaceQueryRequest);

    /**
     * 根据等级填充空间信息
     *
     * @param space
     */
    public void fillSpaceByLevel(Space  space);

    public void checkSpaceAuth(User loginUser,Space space);

    public QueryWrapper<Space> getQueryWrapper(SpaceQueryRequest spaceQueryRequest);
}
