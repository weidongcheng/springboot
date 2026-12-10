package com.atguigu.daijia.model.vo.order;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author: wdc
 * @Date: 2026/12/10 14:06
 * @Description: 当前订单对象
 */
@Data
public class CurrentOrderInfoVo {

	@Schema(description = "订单id")
	private Long orderId;

	@Schema(description = "订单状态")
	private Integer status;

	@Schema(description = "当前订单信息")
	private Boolean isHasCurrentOrder;
}