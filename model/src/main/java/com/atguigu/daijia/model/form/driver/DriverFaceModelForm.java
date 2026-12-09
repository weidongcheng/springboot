package com.atguigu.daijia.model.form.driver;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author: wdc
 * @Date: 2026/12/9 11:36
 * @Description: 司机人脸模型
 */
@Data
public class DriverFaceModelForm {

    @Schema(description = "司机id")
    private Long driverId;

    @Schema(description = "图片 base64 数据")
    private String imageBase64 ;
}
