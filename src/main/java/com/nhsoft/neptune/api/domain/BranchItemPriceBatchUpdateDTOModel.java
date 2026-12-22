package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * BranchItemPriceBatchUpdateDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class BranchItemPriceBatchUpdateDTOModel extends ApiCloudObject {

    @ApiCloudField(value="operator", required=true)
    private String operator;
    @ApiCloudField(value="每批1至200条，同一门店商品及分级不能重复", required=true)
    private List<DetailModel> details;
}
