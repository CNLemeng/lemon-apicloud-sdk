package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * DirectPurchaseReturnConfirmDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class DirectPurchaseReturnConfirmDTOModel extends ApiCloudObject {

    @ApiCloudField(value="return_order_fid", required=true)
    private String returnOrderFid;
    @ApiCloudField(value="app_user_num", required=true)
    private Integer appUserNum;
    @ApiCloudField(value="return_order_date", example="2026-12-10 10:00:00")
    private String returnOrderDate;
    @ApiCloudField(value="return_order_details", required=true)
    private List<DirectPurchaseReturnConfirmDetailDTOModel> returnOrderDetails;
}
