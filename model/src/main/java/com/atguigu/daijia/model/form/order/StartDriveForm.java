package com.atguigu.daijia.model.form.order;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
/**
 * @Author: wdc
 * @Date: 2026/12/14 14:42
 * @Description: 开始代驾
 */
@Data
@Schema(description = "OrderInfo")
public class StartDriveForm {


    @Schema(description = "订单ID")
	private Long orderId;

    @Schema(description = "司机ID")
    private Long driverId;

}