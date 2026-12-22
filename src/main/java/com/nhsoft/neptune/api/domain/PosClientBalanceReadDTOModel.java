package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * PosClientBalanceReadDTO模型
 * 客户余额读取参数
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PosClientBalanceReadDTOModel extends ApiCloudObject {

    @ApiCloudField(value="客户代码（非客户主键）", example="KH001", required=true)
    private String clientCode;
    @ApiCloudField(value="查询门店编号", example="99", required=true)
    private Integer branchNum;
}
