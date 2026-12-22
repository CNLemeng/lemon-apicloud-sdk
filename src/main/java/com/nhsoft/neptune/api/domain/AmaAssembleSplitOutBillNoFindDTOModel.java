package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * AmaAssembleSplitOutBillNoFindDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class AmaAssembleSplitOutBillNoFindDTOModel extends ApiCloudObject {

    @ApiCloudField(value="out_bill_no", example="EXT-20261119-001", required=true)
    private String outBillNo;
}
