package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * PointPolicySaveDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PointPolicySaveDTOModel extends ApiCloudObject {

    @ApiCloudField(value="积分政策编号，不传为新增，传入为修改")
    private String pointPolicyId;
    @ApiCloudField(value="名称")
    private String pointPolicyName;
    @ApiCloudField(value="开始日期")
    private String pointPolicyDateFrom;
    @ApiCloudField(value="结束日期")
    private String pointPolicyDateTo;
    @ApiCloudField(value="point_policy_time_from")
    private String pointPolicyTimeFrom;
    @ApiCloudField(value="point_policy_time_to")
    private String pointPolicyTimeTo;
    @ApiCloudField(value="周一启用")
    private Boolean pointPolicyMonActived;
    @ApiCloudField(value="周二启用")
    private Boolean pointPolicyTuesActived;
    @ApiCloudField(value="周三启用")
    private Boolean pointPolicyWedActived;
    @ApiCloudField(value="周四启用")
    private Boolean pointPolicyThursActived;
    @ApiCloudField(value="周五启用")
    private Boolean pointPolicyFridayActived;
    @ApiCloudField(value="周六启用")
    private Boolean pointPolicySatActived;
    @ApiCloudField(value="周日启用")
    private Boolean pointPolicySunActived;
    @ApiCloudField(value="重复类型：EVERY_DAY 每日，EVERY_MONTH 每月，EVERY_YEAR 每年")
    private String pointPolicyRepeatType;
    @ApiCloudField(value="重复截止日期")
    private String pointPolicyRepeatEnd;
    @ApiCloudField(value="应用/例外门店：except_branch 为 false 时为应用门店，必填；为 true 时为例外门店，可为空")
    private List<Integer> pointPolicyAppliedBranch;
    @ApiCloudField(value="应用会员等级")
    private List<Long> pointPolicyLevelIds;
    @ApiCloudField(value="积分倍数")
    private BigDecimal pointPolicyMultiple;
    @ApiCloudField(value="政策类型：ITEM 商品积分促销，CARD 储值消费积分促销，ALL 积分促销")
    private String pointPolicyType;
    @ApiCloudField(value="全部商品")
    private Boolean pointPolicyAllItem;
    @ApiCloudField(value="商品编号")
    private List<Integer> pointPolicyItemNums;
    @ApiCloudField(value="商品类别代码")
    private List<String> pointPolicyItemCategory;
    @ApiCloudField(value="所有门店传 true，指定门店传 false")
    private Boolean exceptBranch;
    @ApiCloudField(value="操作人", required=true)
    private String operator;
}
