package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * OmsOrderFindDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class OmsOrderFindDTOModel extends ApiCloudObject {

    @ApiCloudField(value="start_time", example="2026-01-01 00:00:00", required=true)
    private String startTime;
    @ApiCloudField(value="end_time", example="2026-01-01 00:00:00", required=true)
    private String endTime;
    @ApiCloudField(value="order_id")
    private String orderId;
    @ApiCloudField(value="platform_order_ids", example="MIX2026062300002")
    private List<String> platformOrderIds;
    @ApiCloudField(value="platforms")
    private List<Integer> platforms;
    @ApiCloudField(value="order_statuses", example="[3]")
    private List<Integer> orderStatuses;
    @ApiCloudField(value="branch_nums", example="[1]")
    private List<Integer> branchNums;
    @ApiCloudField(value="shipping_type", example="1")
    private Integer shippingType;
    @ApiCloudField(value="custom_delivery", example="true")
    private Boolean customDelivery;
    @ApiCloudField(value="查询页码", example="1", required=true)
    private Integer pageNo;
    @ApiCloudField(value="查询分页大小(最大为200)", example="10", required=true)
    private Integer pageSize;
}
