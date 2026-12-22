package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * BranchVO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BranchVOModel extends ApiCloudObject {

    @ApiCloudField(value="branch_num")
    private Integer branchNum;
    @ApiCloudField(value="branch_code")
    private String branchCode;
    @ApiCloudField(value="branch_name")
    private String branchName;
}
