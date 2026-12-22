package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * MixOmsOrderVO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class MixOmsOrderVOModel extends ApiCloudObject {

    @ApiCloudField(value="订单号")
    private Integer id;
    @ApiCloudField(value="门店编号")
    private Integer amaStoreId;
    @ApiCloudField(value="买家备注", example="快速配送")
    private String buyerMessage;
    @ApiCloudField(value="创建时间")
    private String createdAt;
    @ApiCloudField(value="可配送", example="true")
    private Boolean deliverable;
    @ApiCloudField(value="显示订单号", example="99675000001")
    private String displayOrderId;
    @ApiCloudField(value="fetch_goods_time")
    private String fetchGoodsTime;
    @ApiCloudField(value="打包费用", example="1.0")
    private BigDecimal packageFee;
    @ApiCloudField(value="打包编号", example="9967500001")
    private Integer packageNum;
    @ApiCloudField(value="付款金额")
    private BigDecimal payment;
    @ApiCloudField(value="平台")
    private Integer platform;
    @ApiCloudField(value="平台", example="")
    private String platformStr;
    @ApiCloudField(value="运费", example="1.0")
    private BigDecimal postFee;
    @ApiCloudField(value="收货地址", example="")
    private String receiverAddress;
    @ApiCloudField(value="收货人", example="")
    private String receiverName;
    @ApiCloudField(value="收货手机号", example="")
    private String receiverPhone;
    @ApiCloudField(value="退款状态")
    private Integer refundStatus;
    @ApiCloudField(value="序号")
    private Integer seq;
    @ApiCloudField(value="提取方式")
    private Integer shippingType;
    @ApiCloudField(value="状态")
    private Integer status;
    @ApiCloudField(value="标题", example="")
    private String title;
    @ApiCloudField(value="总共费用")
    private BigDecimal totalFee;
    @ApiCloudField(value="是否需要打包", example="false")
    private Boolean needPackage;
    @ApiCloudField(value="商品信息", example="")
    private List<MixOmsOrderDetailVOModel> orderItems;
}
