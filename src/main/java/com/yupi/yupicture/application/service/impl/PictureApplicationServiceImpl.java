package com.yupi.yupicture.application.service.impl;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yupi.yupicture.domain.picture.service.PictureDomainService;
import com.yupi.yupicture.infrastructure.api.aliyunai.AliYunAiApi;
import com.yupi.yupicture.infrastructure.api.aliyunai.model.CreateOutPaintingTaskResponse;
import com.yupi.yupicture.infrastructure.api.CosManager;
import com.yupi.yupicture.infrastructure.mapper.PictureMapper;
import com.yupi.yupicture.interfaces.dto.picture.*;
import com.yupi.yupicture.infrastructure.manager.upload.FilePictureUpload;
import com.yupi.yupicture.infrastructure.manager.upload.UrlPictureUpload;
import com.yupi.yupicture.interfaces.vo.user.UserVO;
import com.yupi.yupicture.domain.picture.entity.Picture;
import com.yupi.yupicture.domain.user.entity.User;
import com.yupi.yupicture.interfaces.vo.picture.PictureVO;
import com.yupi.yupicture.application.service.PictureApplicationService;
import com.yupi.yupicture.application.service.SpaceApplicationService;
import com.yupi.yupicture.application.service.UserApplicationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionTemplate;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

/**
* @author zhonghaoming
* @description 针对表【picture(图片)】的数据库操作Service实现
* @createDate 2025-08-31 15:39:35
*/
@Service
@Slf4j
public class PictureApplicationServiceImpl extends ServiceImpl<PictureMapper, Picture> implements PictureApplicationService {


    @Resource
    private PictureDomainService pictureDomainService;
    @Resource
    private CosManager cosManager;
    @Resource
    private UserApplicationService userApplicationService;
    @Resource
    private UrlPictureUpload urlPictureUpload;


    @Resource
    private SpaceApplicationService spaceApplicationService;
    @Resource
    private FilePictureUpload filePictureUpload;

    @Resource
    private TransactionTemplate transactionTemplate;

    @Resource
    private AliYunAiApi aliYunAiApi;

    @Override
    //TODO
    public PictureVO uploadPicture(Object inputSource, PictureUploadRequest pictureUploadRequest, User loginUser) {
        return pictureDomainService.uploadPicture(inputSource, pictureUploadRequest, loginUser);
    }

    @Override
    public QueryWrapper<Picture> getQueryWrapper(PictureQueryRequest pictureQueryRequest) {
        return pictureDomainService.getQueryWrapper(pictureQueryRequest);
    }


//    @Override
//    public QueryWrapper<Picture> getQueryWrapper(PictureQueryRequest pictureQueryRequest) {
//        QueryWrapper<Picture> queryWrapper = new QueryWrapper<>();
//        if (pictureQueryRequest == null) {
//            return queryWrapper;
//        }
//        // 从对象中取值
//        Long id = pictureQueryRequest.getId();
//        String name = pictureQueryRequest.getName();
//        String introduction = pictureQueryRequest.getIntroduction();
//        String category = pictureQueryRequest.getCategory();
//        List<String> tags = pictureQueryRequest.getTags();
//        Long picSize = pictureQueryRequest.getPicSize();
//        Integer picWidth = pictureQueryRequest.getPicWidth();
//        Integer picHeight = pictureQueryRequest.getPicHeight();
//        Double picScale = pictureQueryRequest.getPicScale();
//        String picFormat = pictureQueryRequest.getPicFormat();
//        String searchText = pictureQueryRequest.getSearchText();
//        Long userId = pictureQueryRequest.getUserId();
//        String sortField = pictureQueryRequest.getSortField();
//        String sortOrder = pictureQueryRequest.getSortOrder();
//        Integer reviewStatus = pictureQueryRequest.getReviewStatus();
//        String reviewMessage = pictureQueryRequest.getReviewMessage();
//        Long reviewerId = pictureQueryRequest.getReviewerId();
//        Long spaceId = pictureQueryRequest.getSpaceId();
//        boolean nullSpaceId = pictureQueryRequest.isNullSpaceId();
//        Date startEditTime = pictureQueryRequest.getStartEditTime();
//        Date endEditTime = pictureQueryRequest.getEndEditTime();
//        // 从多字段中搜索
//        if (StrUtil.isNotBlank(searchText)) {
//            // 需要拼接查询条件
//            queryWrapper.and(qw -> qw.like("name", searchText)
//                    .or()
//                    .like("introduction", searchText)
//            );
//        }
//        queryWrapper.eq(ObjUtil.isNotEmpty(id), "id", id);
//        queryWrapper.eq(ObjUtil.isNotEmpty(userId), "userId", userId);
//        queryWrapper.like(StrUtil.isNotBlank(name), "name", name);
//        queryWrapper.like(StrUtil.isNotBlank(introduction), "introduction", introduction);
//        queryWrapper.like(StrUtil.isNotBlank(picFormat), "picFormat", picFormat);
//        queryWrapper.eq(StrUtil.isNotBlank(category), "category", category);
//        queryWrapper.eq(ObjUtil.isNotEmpty(picWidth), "picWidth", picWidth);
//        queryWrapper.eq(ObjUtil.isNotEmpty(picHeight), "picHeight", picHeight);
//        queryWrapper.eq(ObjUtil.isNotEmpty(picSize), "picSize", picSize);
//        queryWrapper.eq(ObjUtil.isNotEmpty(picScale), "picScale", picScale);
//        queryWrapper.eq(ObjUtil.isNotEmpty(reviewStatus), "reviewStatus", reviewStatus);
//        queryWrapper.like(StrUtil.isNotBlank(reviewMessage), "reviewMessage", reviewMessage);
//        queryWrapper.eq(ObjUtil.isNotEmpty(reviewerId), "reviewerId", reviewerId);
//        queryWrapper.eq(ObjUtil.isNotEmpty(spaceId), "spaceId", spaceId);
//        queryWrapper.isNull(nullSpaceId, "spaceId");
//        queryWrapper.ge(ObjUtil.isNotEmpty(startEditTime),"editTime", startEditTime);
//        queryWrapper.lt(ObjUtil.isNotEmpty(endEditTime),"editTime", endEditTime);
//
//
//        // JSON 数组查询
//        if (CollUtil.isNotEmpty(tags)) {
//            for (String tag : tags) {
//                queryWrapper.like("tags", "\"" + tag + "\"");
//            }
//        }
//        // 排序
//        queryWrapper.orderBy(StrUtil.isNotEmpty(sortField), sortOrder.equals("ascend"), sortField);
//        return queryWrapper;
//    }
    /**
     * 分页获取图片封装
     */
    @Override
    public Page<PictureVO> getPictureVOPage(Page<Picture> picturePage, HttpServletRequest request) {
        List<Picture> pictureList = picturePage.getRecords();
        Page<PictureVO> pictureVOPage = new Page<>(picturePage.getCurrent(), picturePage.getSize(), picturePage.getTotal());
        if (CollUtil.isEmpty(pictureList)) {
            return pictureVOPage;
        }
        /**
         * 1. 关联查询用户信息
         * 2. 填充信息
         * 静态方法：
         * 目标方法是静态方法
         * 例如：PictureVO.objToVo(picture) 可以简写为 PictureVO::objToVo
         * 实例方法（当前情况）：
         * 目标方法是实例方法
         * 参数正好是该实例的对象
         * 例如：picture -> picture.getXXX() 可以简写为 Picture::getXXX
         * 构造方法：
         * 用于创建新对象
         * 例如：list.stream().map(Student::new).collect(Collectors.toList())
         */
        // 对象列表 => 封装对象列表
        List<PictureVO> pictureVOList = pictureList.stream().map(PictureVO::objToVo).collect(Collectors.toList());
        // 1. 关联查询用户信息
        Set<Long> userIdSet = pictureList.stream().map(Picture::getUserId).collect(Collectors.toSet());
        //Collectors.groupingBy() 方法的设计就是将具有相同分类键的元素分组到一个列表中，这是它的标准行为。
        Map<Long, List<User>> userIdUserListMap = userApplicationService.listByIds(userIdSet).stream()
                .collect(Collectors.groupingBy(User::getId));
        // 2. 填充信息
        pictureVOList.forEach(pictureVO -> {
            Long userId = pictureVO.getUserId();
            User user = null;
            if (userIdUserListMap.containsKey(userId)) {
                user = userIdUserListMap.get(userId).get(0);
            }
            pictureVO.setUser(userApplicationService.getUserVO(user));
        });
        pictureVOPage.setRecords(pictureVOList);
        return pictureVOPage;
    }



    @Override
    public PictureVO getPictureVO(Picture picture, HttpServletRequest request) {
        // 对象转封装类
        PictureVO pictureVO = PictureVO.objToVo(picture);
        // 关联查询用户信息
        Long userId = picture.getUserId();
        if (userId != null && userId > 0) {
            User user = userApplicationService.getUserById(userId);
            UserVO userVO = userApplicationService.getUserVO(user);
            pictureVO.setUser(userVO);
        }
        return pictureVO;
    }

    @Override
    public void doPictureReview(PictureReviewRequest pictureReviewRequest, User loginUser) {
        pictureDomainService.doPictureReview(pictureReviewRequest, loginUser);
    }

    @Override
    public Integer uploadPictureByBatch(PictureUploadByBatchRequest pictureUploadByBatchRequest, User loginUser) {
        return pictureDomainService.uploadPictureByBatch(pictureUploadByBatchRequest, loginUser);
    }

    @Async
    @Override
    public void clearPictureFile(Picture oldPicture) {
        pictureDomainService.clearPictureFile(oldPicture);
    }

    @Override
    public void deletePicture(long pictureId, User loginUser){
        pictureDomainService.deletePicture(pictureId, loginUser);
    }

    @Override
    public void editPicture(Picture picture, User loginUser) {
        pictureDomainService.editPicture(picture, loginUser);
    }
    //根据颜色搜索

    @Override
    public List<PictureVO> searchPictureByColor(Long spaceId, String picColor, User loginUser) {
        return pictureDomainService.searchPictureByColor(spaceId, picColor, loginUser);
    }
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void editPictureByBatch(PictureEditByBatchRequest pictureEditByBatchRequest, User loginUser) {
        pictureDomainService.editPictureByBatch(pictureEditByBatchRequest, loginUser);
    }
    @Override
    public CreateOutPaintingTaskResponse createPictureOutPaintingTask(CreatePictureOutPaintingTaskRequest createPictureOutPaintingTaskRequest, User loginUser){
        return pictureDomainService.createPictureOutPaintingTask(createPictureOutPaintingTaskRequest, loginUser);
    }

    @Override
    public void validPicture(Picture picture) {
        picture.validPicture();
    }

    @Override
    public void  checkPictureAuth(Picture picture,User loginUser) {
        pictureDomainService.checkPictureAuth(picture, loginUser);
    }

    @Override
    public void fillReviewParams(Picture picture, User loginUser) {
        pictureDomainService.fillReviewParams(picture, loginUser);
    }
}




