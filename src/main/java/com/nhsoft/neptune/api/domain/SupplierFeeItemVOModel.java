package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * SupplierFeeItemVO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class SupplierFeeItemVOModel extends ApiCloudObject {

    @ApiCloudField(value="item_num")
    private Integer itemNum;
    @ApiCloudField(value="item_code")
    private String itemCode;
    @ApiCloudField(value="item_name")
    private String itemName;
    @ApiCloudField(value="item_barcode")
    private String itemBarcode;
    @ApiCloudField(value="item_spec")
    private String itemSpec;
    @ApiCloudField(value="item_unit")
    private String itemUnit;
    @ApiCloudField(value="item_purchase_unit")
    private String itemPurchaseUnit;
}
