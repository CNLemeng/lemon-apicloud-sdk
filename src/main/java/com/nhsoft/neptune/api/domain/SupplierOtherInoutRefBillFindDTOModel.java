package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * SupplierOtherInoutRefBillFindDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class SupplierOtherInoutRefBillFindDTOModel extends ApiCloudObject {

    @ApiCloudField(value="关联单号（外部流水号）", example="A00001", required=true)
    private String otherInoutRefBill;
    @ApiCloudField(value="关联单据类型，不传则不限制", example="收货单")
    private String otherInoutRefType;
}
