package com.atguigu.daijia.model.form.rules;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;
/**
 * @Author: wdc
 * @Date: 2026/12/14 16:59
 * @Description: 系统奖励请求对象
 */
@Data
public class RewardRuleRequestForm {

    @Schema(description = "代驾时间")
    private Date startTime;

    @Schema(description = "订单个数")
    private Long orderNum;

}
