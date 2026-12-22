package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * OmsDeliveryCreateVO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class OmsDeliveryCreateVOModel extends ApiCloudObject {

    @ApiCloudField(value="order_id")
    private Integer orderId;
    @ApiCloudField(value="platform_order_id")
    private String platformOrderId;
    @ApiCloudField(value="platform")
    private Integer platform;
    @ApiCloudField(value="用于配送聚合状态更新", example="399172258-1")
    private String shopOrderId;
    @ApiCloudField(value="waybill_id")
    private String waybillId;
    @ApiCloudField(value="delivery_id")
    private String deliveryId;
    @ApiCloudField(value="delivery_name")
    private String deliveryName;
    @ApiCloudField(value="order_status")
    private Integer orderStatus;
}
