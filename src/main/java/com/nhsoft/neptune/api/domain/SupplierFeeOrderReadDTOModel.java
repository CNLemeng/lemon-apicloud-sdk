package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * SupplierFeeOrderReadDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class SupplierFeeOrderReadDTOModel extends ApiCloudObject {

    @ApiCloudField(value="supplier_fee_no", example="SF99658990000027", required=true)
    private String supplierFeeNo;
}
