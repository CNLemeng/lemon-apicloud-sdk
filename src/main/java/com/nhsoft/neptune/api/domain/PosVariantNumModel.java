package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * PosVariantNum模型
 * 分级商品须同时传入 item_num 和 item_grade_num，普通商品只传 item_num。不传或为空时不按商品过滤。
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PosVariantNumModel extends ApiCloudObject {

    @ApiCloudField(value="item_num", required=true)
    private Integer itemNum;
    @ApiCloudField(value="item_grade_num")
    private Integer itemGradeNum;
}
