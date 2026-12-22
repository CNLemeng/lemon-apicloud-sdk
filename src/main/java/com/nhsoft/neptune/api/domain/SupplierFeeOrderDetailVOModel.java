package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * SupplierFeeOrderDetailVO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class SupplierFeeOrderDetailVOModel extends ApiCloudObject {

    @ApiCloudField(value="supplier_fee_no")
    private String supplierFeeNo;
    @ApiCloudField(value="supplier_fee_detail_num")
    private Integer supplierFeeDetailNum;
    @ApiCloudField(value="detail_payment_type")
    private String detailPaymentType;
    @ApiCloudField(value="detail_payment_name")
    private String detailPaymentName;
    @ApiCloudField(value="detail_payment_code")
    private String detailPaymentCode;
    @ApiCloudField(value="detail_payment_money")
    private BigDecimal detailPaymentMoney;
    @ApiCloudField(value="detail_payment_date", example="2026-12-14 00:00:00")
    private String detailPaymentDate;
    @ApiCloudField(value="detail_cycle")
    private String detailCycle;
    @ApiCloudField(value="detail_memo")
    private String detailMemo;
    @ApiCloudField(value="detail_payment_rate")
    private BigDecimal detailPaymentRate;
}
