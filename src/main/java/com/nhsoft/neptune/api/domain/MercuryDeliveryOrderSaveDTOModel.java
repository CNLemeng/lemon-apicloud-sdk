package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * MercuryDeliveryOrderSaveDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class MercuryDeliveryOrderSaveDTOModel extends ApiCloudObject {

    @ApiCloudField(value="deliverer_id")
    private Long delivererId;
    @ApiCloudField(value="deliverer_name")
    private String delivererName;
    @ApiCloudField(value="deliverer_phone")
    private String delivererPhone;
    @ApiCloudField(value="delivery_id")
    private String deliveryId;
    @ApiCloudField(value="order_id")
    private String orderId;
    @ApiCloudField(value="weight")
    private BigDecimal weight;
}
