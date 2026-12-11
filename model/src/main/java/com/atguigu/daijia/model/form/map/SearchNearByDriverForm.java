package com.atguigu.daijia.model.form.map;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
/**
 * @Author: wdc
 * @Date: 2026/12/11 11:31
 * @Description: 搜索附近司机
 */
@Data
public class SearchNearByDriverForm {

    @Schema(description = "经度")
    private BigDecimal longitude;

    @Schema(description = "纬度")
    private BigDecimal latitude;

    @Schema(description = "里程")
    private BigDecimal mileageDistance;
}
