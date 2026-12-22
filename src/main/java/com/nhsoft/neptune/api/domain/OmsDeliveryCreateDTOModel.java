package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * OmsDeliveryCreateDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class OmsDeliveryCreateDTOModel extends ApiCloudObject {

    @ApiCloudField(value="platform_order_id", example="38029991272940202", required=true)
    private String platformOrderId;
    @ApiCloudField(value="跨平台订单号重复时必填", example="4")
    private Integer platform;
    @ApiCloudField(value="不传使用门店默认渠道，指定骑手或自动送达配置时须传 SJPS", example="SJPS")
    private String deliveryId;
    @ApiCloudField(value="仅商家配送支持，与骑手手机号同时传入")
    private String riderName;
    @ApiCloudField(value="仅商家配送支持，与骑手姓名同时传入")
    private String riderPhone;
    @ApiCloudField(value="weight")
    private BigDecimal weight;
    @ApiCloudField(value="仅 SJPS 支持，默认关闭")
    private Boolean applySjpsFinishTime;
    @ApiCloudField(value="operator")
    private String operator;
}
