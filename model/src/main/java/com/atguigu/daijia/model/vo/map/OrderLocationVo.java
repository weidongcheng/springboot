package com.atguigu.daijia.model.vo.map;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
/**
 * @Author: wdc
 * @Date: 2026/12/14 14:04
 * @Description: 订单位置信息
 */
@Data
public class OrderLocationVo {

    @Schema(description = "经度")
    private BigDecimal longitude;

    @Schema(description = "纬度")
    private BigDecimal latitude;
}
