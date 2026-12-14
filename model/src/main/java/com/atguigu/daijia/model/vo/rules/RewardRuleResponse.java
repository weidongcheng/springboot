package com.atguigu.daijia.model.vo.rules;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
/**
 * @Author: wdc
 * @Date: 2026/12/14 16:57
 * @Description: 系统奖励返回对象
 */
@Data
public class RewardRuleResponse {


    @Schema(description = "奖励金额")
    private BigDecimal rewardAmount;

}
