package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("核销记录查询请求")
public class VerifierRecordQueryRequest {

    @ApiModelProperty("时间范围: month-本月/halfYear-近半年/all-全部")
    private String timeRange;

    @ApiModelProperty(value = "页码", example = "1")
    private Integer pageNum = 1;

    @ApiModelProperty(value = "每页数量", example = "30")
    private Integer pageSize = 30;
}
