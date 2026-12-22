package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * CardSettlementIdDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class CardSettlementIdDTOModel extends ApiCloudObject {

    @ApiCloudField(value="order_fid", required=true)
    private String orderFid;
}
