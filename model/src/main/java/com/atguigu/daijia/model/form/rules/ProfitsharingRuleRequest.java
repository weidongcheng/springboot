package com.atguigu.daijia.model.form.rules;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
/**
 * @Author: wdc
 * @Date: 2026/12/15 9:55
 * @Description: 分账规则请求对象
 */
@Data
public class ProfitsharingRuleRequest {

    @Schema(description = "订单金额")
    private BigDecimal orderAmount;

    @Schema(description = "当天完成订单个数")
    private Long orderNum;

}
