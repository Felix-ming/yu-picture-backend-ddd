package com.yupi.yupicturebackend.model.dto.picture;

import lombok.Data;

import java.io.Serializable;

@Data
public class PictureUploadRequest implements Serializable {
  
    /**  
     * 图片 id（用于修改）  
     */  
    private Long id;

    //空间id
    private Long spaceId;
  
    private static final long serialVersionUID = 1L;


    private String picName;
    /**
     * 图片上传路径前缀
     */
    private String fileUrl;
}
