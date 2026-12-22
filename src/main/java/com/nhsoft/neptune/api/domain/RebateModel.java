package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * Rebate模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class RebateModel extends ApiCloudObject {

    @ApiCloudField(value="detail_payment_type", example="应收", required=true)
    private String detailPaymentType;
    @ApiCloudField(value="detail_payment_name")
    private String detailPaymentName;
    @ApiCloudField(value="detail_payment_code")
    private String detailPaymentCode;
    @ApiCloudField(value="detail_payment_date", example="2026-12-01 00:00:00", required=true)
    private String detailPaymentDate;
    @ApiCloudField(value="detail_cycle", example="每月", required=true)
    private String detailCycle;
    @ApiCloudField(value="detail_memo")
    private String detailMemo;
    @ApiCloudField(value="detail_payment_rate", example="0.01", required=true)
    private BigDecimal detailPaymentRate;
}
