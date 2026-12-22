package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * PromotionOrderPosItemPromotionFindDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PromotionOrderPosItemPromotionFindDTOModel extends ApiCloudObject {

    @ApiCloudField(value="date_from", example="2026-10-01", required=true)
    private String dateFrom;
    @ApiCloudField(value="date_to", example="2026-10-02", required=true)
    private String dateTo;
    @ApiCloudField(value="分级商品须同时传入 item_num 和 item_grade_num，普通商品只传 item_num。不传或为空时不按商品过滤。")
    private List<PosVariantNumModel> items;
    @ApiCloudField(value="applied_branch_nums", example="[1,6]")
    private List<Integer> appliedBranchNums;
    @ApiCloudField(value="POLICY_PROMOTION: 促销特价，POLICY_PROMOTION_QUANTITY: 超量特价，POLICY_PROMOTION_MONEY: 超额奖励，POLICY_PRESENT: 赠品促销，POLICY_DISCOUNT: 超额折扣，POLICY_PACKAGE: 打包促销，POLICY_TIMESLOT: 时段促销", example="[\"POLICY_PROMOTION\",\"POLICY_DISCOUNT\"]")
    private List<String> promotionOrderTypes;
    @ApiCloudField(value="", example="[\"SINGLE_PRICE\",\"SINGLE_DISCOUNT\"]")
    private List<String> promotionOrderSubTypes;
    @ApiCloudField(value="spec_nums")
    private List<Long> specNums;
}
