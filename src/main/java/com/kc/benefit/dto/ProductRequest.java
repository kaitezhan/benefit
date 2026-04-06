package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 商品新增/编辑请求
 */
@Data
@ApiModel("商品请求")
public class ProductRequest {
    
    @ApiModelProperty(hidden = true)
    private Long id;
    
    // ===== 商品基础信息 =====
    
    @NotBlank(message = "商品名称(简体)不能为空")
    @Size(max = 50, message = "商品名称不能超过50个字")
    @ApiModelProperty("商品名称(简体)")
    private String nameZh;
    
    @NotBlank(message = "商品名称(繁体)不能为空")
    @Size(max = 50, message = "商品名称不能超过50个字")
    @ApiModelProperty("商品名称(繁体)")
    private String nameHk;
    
    @Size(max = 100, message = "副标题不能超过100个字")
    @ApiModelProperty("副标题(简体)")
    private String subtitleZh;
    
    @Size(max = 100, message = "副标题不能超过100个字")
    @ApiModelProperty("副标题(繁体)")
    private String subtitleHk;
    
    @NotNull(message = "商家ID不能为空")
    @ApiModelProperty("商家ID")
    private Long merchantId;
    
    @NotBlank(message = "券码生成方式不能为空")
    @ApiModelProperty("券码生成方式: FIXED/AUTO")
    private String codeType;
    
    // ===== 图片信息 =====
    
    @NotBlank(message = "缩略图(简体)不能为空")
    @ApiModelProperty("缩略图URL(简体)")
    private String thumbnailZh;
    
    @NotBlank(message = "缩略图(繁体)不能为空")
    @ApiModelProperty("缩略图URL(繁体)")
    private String thumbnailHk;
    
    @ApiModelProperty("轮播图URL列表(简体)")
    private List<String> carouselZh;
    
    @ApiModelProperty("轮播图URL列表(繁体)")
    private List<String> carouselHk;
    
    // ===== 价格信息 =====
    
    @NotNull(message = "面值(RMB)不能为空")
    @DecimalMin(value = "0.01", message = "面值必须大于0")
    @ApiModelProperty("面值(RMB)")
    private BigDecimal faceValueRmb;
    
    @NotNull(message = "面值(HKD)不能为空")
    @DecimalMin(value = "0.01", message = "面值必须大于0")
    @ApiModelProperty("面值(HKD)")
    private BigDecimal faceValueHkd;
    
    // ===== 排序和置顶 =====
    
    @Min(value = 0, message = "排序权重最小为0")
    @Max(value = 9999, message = "排序权重最大为9999")
    @ApiModelProperty("排序权重 0-9999，数值越大越靠前")
    private Integer sortWeight = 0;
    
    @ApiModelProperty("是否置顶: false-否 true-是")
    private Boolean isTop = false;
    
    // ===== 上架时间 =====
    
    @NotNull(message = "上架开始时间不能为空")
    @ApiModelProperty("上架开始时间")
    private LocalDateTime shelfStartTime;
    
    @NotNull(message = "上架结束时间不能为空")
    @ApiModelProperty("上架结束时间")
    private LocalDateTime shelfEndTime;
    
    // ===== 使用规则 =====
    
    @NotBlank(message = "有效期类型不能为空")
    @ApiModelProperty("有效期类型: DAYS/PERIOD")
    private String validityType;
    
    @Min(value = 1, message = "有效期天数最小为1")
    @Max(value = 3650, message = "有效期天数最大为3650")
    @ApiModelProperty("有效期天数(validityType=DAYS时有效)")
    private Integer validityDays;
    
    @ApiModelProperty("有效期开始日期(validityType=PERIOD时有效)")
    private LocalDate validityStartDate;
    
    @ApiModelProperty("有效期结束日期(validityType=PERIOD时有效)")
    private LocalDate validityEndDate;
    
    @ApiModelProperty("不可用日期类型: WEEKEND/HOLIDAY，多选用逗号分隔")
    private String unavailableType;
    
    @ApiModelProperty("不可用节假日ID列表")
    private List<Long> unavailableHolidayIds;
    
    @NotBlank(message = "适用范围不能为空")
    @ApiModelProperty("适用范围")
    private String usageScope;
    
    @NotBlank(message = "使用说明(简体)不能为空")
    @ApiModelProperty("使用说明(简体)")
    private String usageDescZh;
    
    @NotBlank(message = "使用说明(繁体)不能为空")
    @ApiModelProperty("使用说明(繁体)")
    private String usageDescHk;
    
    @NotEmpty(message = "适用门店不能为空")
    @ApiModelProperty("适用门店ID列表")
    private List<Long> applicableStoreIds;
    
    // ===== 库存和限领 =====
    
    @NotNull(message = "库存总数量不能为空")
    @Min(value = 1, message = "库存总数量最小为1")
    @ApiModelProperty("库存总数量")
    private Integer totalStock;
    
    @Min(value = 0, message = "每人限领数量不能为负数")
    @ApiModelProperty("每人限领数量 0-不限制")
    private Integer limitPerUser = 0;
    
    @Min(value = 0, message = "每人每天限领数量不能为负数")
    @ApiModelProperty("每人每天限领数量 0-不限制")
    private Integer limitPerDay = 0;
    
    @Min(value = 0, message = "每人每月限领数量不能为负数")
    @ApiModelProperty("每人每月限领数量 0-不限制")
    private Integer limitPerMonth = 0;
    
    // ===== 其他 =====
    
    @Size(max = 200, message = "备注不能超过200个字")
    @ApiModelProperty("备注")
    private String remark;
    
    @ApiModelProperty("是否保存为草稿")
    private Boolean saveAsDraft = false;
}
