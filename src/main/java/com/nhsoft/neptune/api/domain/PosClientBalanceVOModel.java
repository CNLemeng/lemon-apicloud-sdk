package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * PosClientBalanceVO模型
 * 客户余额
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PosClientBalanceVOModel extends ApiCloudObject {

    @ApiCloudField(value="客户余额，预收为正、欠款为负", example="1000.0")
    private BigDecimal balance;
    @ApiCloudField(value="信用额度，未启用授信时为0", example="500.0")
    private BigDecimal clientCreditLimit;
    @ApiCloudField(value="冻结金额", example="200.0")
    private BigDecimal coldMoney;
    @ApiCloudField(value="可用金额＝余额＋信用额度－冻结金额", example="1300.0")
    private BigDecimal creditLine;
}
