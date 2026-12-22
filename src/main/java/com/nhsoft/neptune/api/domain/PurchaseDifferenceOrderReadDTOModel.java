package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * PurchaseDifferenceOrderReadDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PurchaseDifferenceOrderReadDTOModel extends ApiCloudObject {

    @ApiCloudField(value="difference_order_fid", example="PD99675010000001", required=true)
    private String differenceOrderFid;
}
