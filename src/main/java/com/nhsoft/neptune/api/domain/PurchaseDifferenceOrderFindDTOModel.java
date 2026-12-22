package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * PurchaseDifferenceOrderFindDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PurchaseDifferenceOrderFindDTOModel extends ApiCloudObject {

    @ApiCloudField(value="fid", example="PD99675")
    private String fid;
    @ApiCloudField(value="accurate_fids", example="[\"PD99675010000001\"]")
    private List<String> accurateFids;
    @ApiCloudField(value="branch_nums", example="[1,2]")
    private List<Integer> branchNums;
    @ApiCloudField(value="supplier_nums", example="[996750001]")
    private List<Integer> supplierNums;
    @ApiCloudField(value="date_from", example="2026-12-01 00:00:00")
    private String dateFrom;
    @ApiCloudField(value="date_to", example="2026-12-02 23:59:59")
    private String dateTo;
    @ApiCloudField(value="state_code", example="3")
    private Integer stateCode;
    @ApiCloudField(value="page_no", example="1", required=true)
    private Integer pageNo;
    @ApiCloudField(value="page_size", example="100", required=true)
    private Integer pageSize;
    @ApiCloudField(value="with_detail", example="true")
    private Boolean withDetail;
}
