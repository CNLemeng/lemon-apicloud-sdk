package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * DirectPurchaseReturnVoidDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class DirectPurchaseReturnVoidDTOModel extends ApiCloudObject {

    @ApiCloudField(value="app_user_num", required=true)
    private Integer appUserNum;
    @ApiCloudField(value="return_order_fids", required=true)
    private List<String> returnOrderFids;
    @ApiCloudField(value="purchase_order_cancel_reason")
    private String purchaseOrderCancelReason;
}
