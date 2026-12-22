package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * SupplierFeeLadderVO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class SupplierFeeLadderVOModel extends ApiCloudObject {

    @ApiCloudField(value="supplier_fee_no")
    private String supplierFeeNo;
    @ApiCloudField(value="supplier_fee_ladder_num")
    private Integer supplierFeeLadderNum;
    @ApiCloudField(value="fee_ladder_money")
    private BigDecimal feeLadderMoney;
    @ApiCloudField(value="fee_ladder_rate")
    private BigDecimal feeLadderRate;
    @ApiCloudField(value="fee_ladder_memo")
    private String feeLadderMemo;
}
