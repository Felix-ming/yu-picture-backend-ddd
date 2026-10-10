package com.yupi.yupicture.application.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.yupi.yupicture.interfaces.dto.spaceuser.SpaceUserAddRequest;
import com.yupi.yupicture.interfaces.dto.spaceuser.SpaceUserQueryRequest;
import com.yupi.yupicture.domain.space.entity.SpaceUser;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yupi.yupicture.interfaces.vo.space.SpaceUserVO;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
* @author zhonghaoming
* @description 针对表【space_user(空间用户关联)】的数据库操作Service
* @createDate 2025-09-09 01:19:40
*/
@Service
public interface SpaceUserApplicationService extends IService<SpaceUser> {

   /**
     * 添加空间成员
     *
     * @param spaceAddRequest
     * @param
     * @return
     */
    long addSpaceUser(SpaceUserAddRequest spaceAddRequest);
    /**
     * 校验空间成员
     *
     * @param space
     */
    void validSpaceUser(SpaceUser space, boolean add);
    /**
     * 获取空间成员包装类
     *
     * @param spaceUser
     * @param request
     * @return
     */
    SpaceUserVO getSpaceUserVO(SpaceUser spaceUser, HttpServletRequest request);
    /**
     * 获取空间成员包装类（list）
     *
     * @param
     * @param
     * @return
     */
    List<SpaceUserVO> getSpaceUserVOList(List<SpaceUser> spaceUserList);


    /**
     * 获取查询条件
     *
     * @param spaceUserQueryRequest
     * @return
     */
    QueryWrapper<SpaceUser> getQueryWrapper(SpaceUserQueryRequest spaceUserQueryRequest);

}
