package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * DeliveryOrderStatusUpdateDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class DeliveryOrderStatusUpdateDTOModel extends ApiCloudObject {

    @ApiCloudField(value="action_msg")
    private String actionMsg;
    @ApiCloudField(value="delivery_pictures")
    private List<String> deliveryPictures;
    @ApiCloudField(value="order_status", example="201", required=true)
    private Integer orderStatus;
    @ApiCloudField(value="rider_name")
    private String riderName;
    @ApiCloudField(value="rider_phone")
    private String riderPhone;
    @ApiCloudField(value="shop_order_id", required=true)
    private String shopOrderId;
}
