package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * MixOmsOrderDetailVO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class MixOmsOrderDetailVOModel extends ApiCloudObject {

    @ApiCloudField(value="进销存商品编号", example="")
    private String amaItemId;
    @ApiCloudField(value="商品编号")
    private Integer id;
    @ApiCloudField(value="is_giveaway")
    private Boolean isGiveaway;
    @ApiCloudField(value="num")
    private Integer num;
    @ApiCloudField(value="支付金额", example="1.0")
    private BigDecimal payment;
    @ApiCloudField(value="单价", example="5.0")
    private BigDecimal price;
    @ApiCloudField(value="退款状态")
    private Integer refundStatus;
    @ApiCloudField(value="退款编号")
    private Integer refundedNum;
    @ApiCloudField(value="规格名称", example="")
    private String specName;
    @ApiCloudField(value="title")
    private String title;
    @ApiCloudField(value="total_ama_num")
    private BigDecimal totalAmaNum;
    @ApiCloudField(value="总费用")
    private BigDecimal totalFee;
    @ApiCloudField(value="备注", example="")
    private String remark;
}
