package com.yupi.yupicture.interfaces.assembler;


import cn.hutool.core.bean.BeanUtil;
import com.yupi.yupicture.domain.user.entity.User;
import com.yupi.yupicture.interfaces.dto.user.UserAddRequest;
import com.yupi.yupicture.interfaces.dto.user.UserUpdateRequest;

public class UserAssembler {

    public static User toUserEntity(UserAddRequest userAddRequest){
        User user = new User();
        BeanUtil.copyProperties(userAddRequest, user);
        return user;
    }

    public static User toUserEntity(UserUpdateRequest userAddRequest){
        User user = new User();
        BeanUtil.copyProperties(userAddRequest, user);
        return user;
    }
}
