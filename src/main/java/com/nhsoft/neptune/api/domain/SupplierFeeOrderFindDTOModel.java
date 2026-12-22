package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * SupplierFeeOrderFindDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class SupplierFeeOrderFindDTOModel extends ApiCloudObject {

    @ApiCloudField(value="date_type", example="制单时间", required=true)
    private String dateType;
    @ApiCloudField(value="date_from", required=true)
    private String dateFrom;
    @ApiCloudField(value="date_to", required=true)
    private String dateTo;
    @ApiCloudField(value="查询页码", example="1", required=true)
    private Integer pageNo;
    @ApiCloudField(value="查询分页大小(最大200)", example="10", required=true)
    private Integer pageSize;
}
