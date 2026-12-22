package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * Ladder模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class LadderModel extends ApiCloudObject {

    @ApiCloudField(value="fee_ladder_money", required=true)
    private BigDecimal feeLadderMoney;
    @ApiCloudField(value="fee_ladder_rate", example="0.02", required=true)
    private BigDecimal feeLadderRate;
    @ApiCloudField(value="fee_ladder_memo")
    private String feeLadderMemo;
}
