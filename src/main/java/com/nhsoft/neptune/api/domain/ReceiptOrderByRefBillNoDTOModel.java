package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * ReceiptOrderByRefBillNoDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ReceiptOrderByRefBillNoDTOModel extends ApiCloudObject {

    @ApiCloudField(value="关联单号（要货单号）", example="YH000001", required=true)
    private String refBillNo;
}
