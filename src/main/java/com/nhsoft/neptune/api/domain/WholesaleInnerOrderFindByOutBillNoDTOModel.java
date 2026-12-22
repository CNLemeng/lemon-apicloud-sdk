package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * WholesaleInnerOrderFindByOutBillNoDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class WholesaleInnerOrderFindByOutBillNoDTOModel extends ApiCloudObject {

    @ApiCloudField(value="inner_order_out_bill_no", example="OF9965800000058", required=true)
    private String innerOrderOutBillNo;
}
