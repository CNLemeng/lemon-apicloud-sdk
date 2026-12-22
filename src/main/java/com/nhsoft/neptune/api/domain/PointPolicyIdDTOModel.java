package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * PointPolicyIdDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PointPolicyIdDTOModel extends ApiCloudObject {

    @ApiCloudField(value="积分政策编号", required=true)
    private String pointPolicyId;
}
