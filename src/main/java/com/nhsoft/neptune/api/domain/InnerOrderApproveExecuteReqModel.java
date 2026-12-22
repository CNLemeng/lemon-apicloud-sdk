package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * InnerOrderApproveExecuteReq模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class InnerOrderApproveExecuteReqModel extends ApiCloudObject {

    @ApiCloudField(value="内部申请单号", example="", required=true)
    private String innerOrderFid;
    @ApiCloudField(value="批复操作人", example="", required=true)
    private String innerOrderOperator;
    @ApiCloudField(value="批复备注", example="")
    private String innerOrderApproveMemo;
    @ApiCloudField(value="调入仓库编号", required=true)
    private Integer inStorehouseNum;
    @ApiCloudField(value="完整批复明细，每条原明细均需提交；不批复的数量传0", example="", required=true)
    private List<DetailModel> innerOrderDetails;
}
