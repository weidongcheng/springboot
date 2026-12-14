package com.atguigu.daijia.model.form.map;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
/**
 * @Author: wdc
 * @Date: 2026/12/14 16:01
 * @Description: 订单服务位置
 */
@Data
public class OrderServiceLocationForm {

    @Schema(description = "订单id")
    private Long orderId;

    @Schema(description = "经度")
    private BigDecimal longitude;

    @Schema(description = "纬度")
    private BigDecimal latitude;

}
