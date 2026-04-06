package com.kc.benefit.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 商品详情VO
 */
@Data
@ApiModel("商品详情信息")
public class ProductDetailVO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @ApiModelProperty("主键ID")
    private Long id;
    
    @ApiModelProperty("商品编号")
    private String productNo;
    
    @ApiModelProperty("商品名称(简体)")
    private String nameZh;
    
    @ApiModelProperty("商品名称(繁体)")
    private String nameHk;
    
    @ApiModelProperty("副标题(简体)")
    private String subtitleZh;
    
    @ApiModelProperty("副标题(繁体)")
    private String subtitleHk;
    
    @ApiModelProperty("使用说明(简体)")
    private String usageDescZh;
    
    @ApiModelProperty("使用说明(繁体)")
    private String usageDescHk;
    
    @ApiModelProperty("商家ID")
    private Long merchantId;
    
    @ApiModelProperty("商家名称(简体)")
    private String merchantNameZh;
    
    @ApiModelProperty("商家名称(繁体)")
    private String merchantNameHk;
    
    @ApiModelProperty("所属类目")
    private String category;
    
    @ApiModelProperty("所属区域")
    private String region;
    
    @ApiModelProperty("券码生成方式")
    private String codeType;
    
    @ApiModelProperty("缩略图(简体)")
    private String thumbnailZh;
    
    @ApiModelProperty("缩略图(繁体)")
    private String thumbnailHk;
    
    @ApiModelProperty("轮播图列表(简体)")
    private List<String> carouselZh;
    
    @ApiModelProperty("轮播图列表(繁体)")
    private List<String> carouselHk;
    
    @ApiModelProperty("面值(RMB)")
    private BigDecimal faceValueRmb;
    
    @ApiModelProperty("面值(HKD)")
    private BigDecimal faceValueHkd;
    
    @ApiModelProperty("上架开始时间")
    private LocalDateTime shelfStartTime;
    
    @ApiModelProperty("上架结束时间")
    private LocalDateTime shelfEndTime;
    
    @ApiModelProperty("排序权重")
    private Integer sortWeight;
    
    @ApiModelProperty("是否置顶")
    private Boolean isTop;
    
    // ===== 使用规则 =====
    
    @ApiModelProperty("有效期类型")
    private String validityType;
    
    @ApiModelProperty("有效期天数")
    private Integer validityDays;
    
    @ApiModelProperty("有效期开始日期")
    private LocalDate validityStartDate;
    
    @ApiModelProperty("有效期结束日期")
    private LocalDate validityEndDate;
    
    @ApiModelProperty("不可用日期类型")
    private String unavailableType;
    
    @ApiModelProperty("不可用节假日名称列表")
    private List<String> unavailableHolidayNames;
    
    @ApiModelProperty("适用范围")
    private String usageScope;
    
    @ApiModelProperty("适用门店列表")
    private List<StoreVO> applicableStores;
    
    // ===== 库存信息 =====
    
    @ApiModelProperty("库存总数量")
    private Integer totalStock;
    
    @ApiModelProperty("剩余库存数量")
    private Integer remainStock;
    
    @ApiModelProperty("已领取数量")
    private Integer receivedCount;
    
    @ApiModelProperty("已核销数量")
    private Integer verifiedCount;
    
    @ApiModelProperty("每人限领数量")
    private Integer limitPerUser;
    
    @ApiModelProperty("每人每天限领数量")
    private Integer limitPerDay;
    
    @ApiModelProperty("每人每月限领数量")
    private Integer limitPerMonth;
    
    @ApiModelProperty("状态")
    private Integer status;
    
    @ApiModelProperty("备注")
    private String remark;
    
    @ApiModelProperty("创建时间")
    private LocalDateTime createTime;
    
    @ApiModelProperty("更新时间")
    private LocalDateTime updateTime;
}
