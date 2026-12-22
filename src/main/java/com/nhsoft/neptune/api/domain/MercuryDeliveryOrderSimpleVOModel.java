package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * MercuryDeliveryOrderSimpleVO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class MercuryDeliveryOrderSimpleVOModel extends ApiCloudObject {

    @ApiCloudField(value="request_order_id")
    private String requestOrderId;
}
