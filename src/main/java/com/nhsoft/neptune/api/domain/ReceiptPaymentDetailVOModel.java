package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * ReceiptPaymentDetailVO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ReceiptPaymentDetailVOModel extends ApiCloudObject {

    @ApiCloudField(value="收款单号，付款跳转时传给 receiptPaymentOrderId", example="R000001")
    private String id;
    @ApiCloudField(value="关联单号", example="YH000001")
    private String refBillNo;
    @ApiCloudField(value="冻结单号，不用于付款跳转", example="A000001")
    private String confirmedId;
    @ApiCloudField(value="付款状态（NO_PAY 待付款、CANCEL_PAY 申诉、ALL_PAY 已付款、CONFIRMED 冻结中、REJECT 作废）", example="NO_PAY")
    private String payType;
    @ApiCloudField(value="总金额", example="100.0")
    private BigDecimal totalAmount;
}
