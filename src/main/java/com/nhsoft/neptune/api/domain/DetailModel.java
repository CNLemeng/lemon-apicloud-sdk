package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * Detail模型
 * 每批1至200条，同一门店商品及分级不能重复
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class DetailModel extends ApiCloudObject {

    @ApiCloudField(value="不支持99店", required=true)
    private Integer branchNum;
    @ApiCloudField(value="item_num", required=true)
    private Integer itemNum;
    @ApiCloudField(value="分级商品必填，普通商品不传")
    private Integer itemGradeNum;
    @ApiCloudField(value="branch_item_regular_price")
    private BigDecimal branchItemRegularPrice;
    @ApiCloudField(value="branch_item_level2_price")
    private BigDecimal branchItemLevel2Price;
    @ApiCloudField(value="branch_item_level3_price")
    private BigDecimal branchItemLevel3Price;
    @ApiCloudField(value="branch_item_level4_price")
    private BigDecimal branchItemLevel4Price;
    @ApiCloudField(value="branch_item_min_price")
    private BigDecimal branchItemMinPrice;
    @ApiCloudField(value="branch_item_max_price")
    private BigDecimal branchItemMaxPrice;
}
