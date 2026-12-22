package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * PointPolicyVO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PointPolicyVOModel extends ApiCloudObject {

    @ApiCloudField(value="积分政策编号")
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
    @ApiCloudField(value="应用会员等级")
    private List<Long> pointPolicyLevelIds;
    @ApiCloudField(value="重复类型：EVERY_DAY 每日，EVERY_MONTH 每月，EVERY_YEAR 每年")
    private String pointPolicyRepeatType;
    @ApiCloudField(value="重复截止日期")
    private String pointPolicyRepeatEnd;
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
    @ApiCloudField(value="积分倍数")
    private BigDecimal pointPolicyMultiple;
    @ApiCloudField(value="是否启用")
    private Boolean pointPolicyStatus;
    @ApiCloudField(value="创建人")
    private String pointPolicyCreator;
    @ApiCloudField(value="政策类型：ITEM 商品积分促销，CARD 储值消费积分促销，ALL 积分促销")
    private String pointPolicyType;
    @ApiCloudField(value="作废人")
    private String pointPolicyCancelOperator;
    @ApiCloudField(value="作废时间")
    private String pointPolicyCancelTime;
    @ApiCloudField(value="明细")
    private List<Integer> pointPolicyItemNums;
    @ApiCloudField(value="所有门店为 true，指定门店为 false")
    private Boolean exceptBranch;
    @ApiCloudField(value="point_policy_applied_branch")
    private List<Integer> pointPolicyAppliedBranch;
}
