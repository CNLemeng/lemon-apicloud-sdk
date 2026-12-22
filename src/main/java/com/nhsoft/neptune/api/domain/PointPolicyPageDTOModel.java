package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * PointPolicyPageDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PointPolicyPageDTOModel extends ApiCloudObject {

    @ApiCloudField(value="关键字，按积分政策名称模糊查询")
    private String keywords;
    @ApiCloudField(value="是否启用，不传时查询所有状态")
    private Boolean pointPolicyStatus;
    @ApiCloudField(value="查询页码，从1开始", example="1", required=true)
    private Integer pageNo;
    @ApiCloudField(value="每页条数，最大200", example="100", required=true)
    private Integer pageSize;
}
