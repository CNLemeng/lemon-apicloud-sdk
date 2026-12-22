package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * StorehouseVO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class StorehouseVOModel extends ApiCloudObject {

    @ApiCloudField(value="branch_num")
    private Integer branchNum;
    @ApiCloudField(value="storehouse_num")
    private Integer storehouseNum;
    @ApiCloudField(value="storehouse_code")
    private String storehouseCode;
    @ApiCloudField(value="storehouse_name")
    private String storehouseName;
}
