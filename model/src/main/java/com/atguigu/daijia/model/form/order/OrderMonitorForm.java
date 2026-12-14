package com.atguigu.daijia.model.form.order;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
/**
 * @Author: wdc
 * @Date: 2026/12/14 16:17
 * @Description: 订单监控
 */
@Data
@Schema(description = "订单监控")
public class OrderMonitorForm {

    @Schema(description = "订单ID")
	private Long orderId;

    @Schema(description = "监控内容")
    private String content;

}