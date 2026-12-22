package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * PurchaseDifferenceOrderDetailVO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PurchaseDifferenceOrderDetailVOModel extends ApiCloudObject {

    @ApiCloudField(value="detail_num", example="1")
    private Integer detailNum;
    @ApiCloudField(value="item_num", example="3057")
    private Integer itemNum;
    @ApiCloudField(value="receive_order_detail_num", example="1")
    private Integer receiveOrderDetailNum;
    @ApiCloudField(value="item_item_code", example="0102034")
    private String itemItemCode;
    @ApiCloudField(value="item_item_barcode", example="6973647365518")
    private String itemItemBarcode;
    @ApiCloudField(value="item_item_name", example="妙可蓝多高钙缤纷水果味奶酪棒90g")
    private String itemItemName;
    @ApiCloudField(value="item_item_spec", example="1004")
    private String itemItemSpec;
    @ApiCloudField(value="item_item_unit", example="袋")
    private String itemItemUnit;
    @ApiCloudField(value="item_receive_qty", example="4.0")
    private BigDecimal itemReceiveQty;
    @ApiCloudField(value="item_purchase_qty", example="0.0")
    private BigDecimal itemPurchaseQty;
    @ApiCloudField(value="item_qty", example="-4.0")
    private BigDecimal itemQty;
    @ApiCloudField(value="item_purchase_base_qty", example="0.0")
    private BigDecimal itemPurchaseBaseQty;
    @ApiCloudField(value="item_receive_base_qty", example="-4.0")
    private BigDecimal itemReceiveBaseQty;
    @ApiCloudField(value="item_base_qty", example="-4.0")
    private BigDecimal itemBaseQty;
    @ApiCloudField(value="item_use_qty", example="4.0")
    private BigDecimal itemUseQty;
    @ApiCloudField(value="item_purchase_use_qty", example="0.0")
    private BigDecimal itemPurchaseUseQty;
    @ApiCloudField(value="item_receive_use_qty", example="4.0")
    private BigDecimal itemReceiveUseQty;
    @ApiCloudField(value="item_difference_use_qty", example="-4.0")
    private BigDecimal itemDifferenceUseQty;
    @ApiCloudField(value="item_use_rate", example="1")
    private BigDecimal itemUseRate;
    @ApiCloudField(value="item_use_unit", example="袋")
    private String itemUseUnit;
    @ApiCloudField(value="item_price", example="1.5")
    private BigDecimal itemPrice;
    @ApiCloudField(value="item_use_price", example="1.5")
    private BigDecimal itemUsePrice;
    @ApiCloudField(value="item_base_price", example="1.5")
    private BigDecimal itemBasePrice;
    @ApiCloudField(value="item_purchase_money", example="0.0")
    private BigDecimal itemPurchaseMoney;
    @ApiCloudField(value="item_receive_money", example="6.0")
    private BigDecimal itemReceiveMoney;
    @ApiCloudField(value="item_money", example="-6.0")
    private BigDecimal itemMoney;
    @ApiCloudField(value="item_memo")
    private String itemMemo;
}
