package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * PurchaseDifferenceOrderVO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PurchaseDifferenceOrderVOModel extends ApiCloudObject {

    @ApiCloudField(value="difference_order_fid", example="PD99658990000001")
    private String differenceOrderFid;
    @ApiCloudField(value="difference_order_receive_order_fid", example="PI99658992612150007")
    private String differenceOrderReceiveOrderFid;
    @ApiCloudField(value="difference_order_purchase_order_fid", example="PO99658992612150003")
    private String differenceOrderPurchaseOrderFid;
    @ApiCloudField(value="branch_num", example="99")
    private Integer branchNum;
    @ApiCloudField(value="branch_name", example="管理中心")
    private String branchName;
    @ApiCloudField(value="storehouse_num", example="996580004")
    private Integer storehouseNum;
    @ApiCloudField(value="storehouse_name", example="开发仓库1")
    private String storehouseName;
    @ApiCloudField(value="supplier_num", example="996580173")
    private Integer supplierNum;
    @ApiCloudField(value="supplier_code", example="000000000003")
    private String supplierCode;
    @ApiCloudField(value="supplier_name", example="00000000003")
    private String supplierName;
    @ApiCloudField(value="state_code", example="7")
    private Integer stateCode;
    @ApiCloudField(value="state_name", example="制单|审核|作废")
    private String stateName;
    @ApiCloudField(value="difference_order_total_money", example="-9.0")
    private BigDecimal differenceOrderTotalMoney;
    @ApiCloudField(value="difference_order_purchase_money", example="13.5")
    private BigDecimal differenceOrderPurchaseMoney;
    @ApiCloudField(value="difference_order_receive_money", example="22.5")
    private BigDecimal differenceOrderReceiveMoney;
    @ApiCloudField(value="difference_order_date", example="2026-12-15 00:00:00")
    private String differenceOrderDate;
    @ApiCloudField(value="difference_order_payment_date", example="2026-12-15 00:00:00")
    private String differenceOrderPaymentDate;
    @ApiCloudField(value="difference_order_create_time", example="2026-12-15 15:36:38")
    private String differenceOrderCreateTime;
    @ApiCloudField(value="difference_order_audit_time", example="2026-12-15 15:36:47")
    private String differenceOrderAuditTime;
    @ApiCloudField(value="difference_order_creator", example="admin")
    private String differenceOrderCreator;
    @ApiCloudField(value="difference_order_auditor", example="admin")
    private String differenceOrderAuditor;
    @ApiCloudField(value="difference_order_operator", example="admin")
    private String differenceOrderOperator;
    @ApiCloudField(value="difference_order_department", example="测试部门2")
    private String differenceOrderDepartment;
    @ApiCloudField(value="difference_order_department_id", example="9965800000048")
    private String differenceOrderDepartmentId;
    @ApiCloudField(value="difference_order_invoice_no")
    private String differenceOrderInvoiceNo;
    @ApiCloudField(value="difference_order_invoice_date", example="2026-12-15 15:36:47")
    private String differenceOrderInvoiceDate;
    @ApiCloudField(value="difference_order_cancel_operator", example="admin")
    private String differenceOrderCancelOperator;
    @ApiCloudField(value="difference_order_cancel_time", example="2026-12-18 14:57:14")
    private String differenceOrderCancelTime;
    @ApiCloudField(value="difference_order_print_count", example="0")
    private Integer differenceOrderPrintCount;
    @ApiCloudField(value="difference_order_memo", example="根据收货单[PI99658992612150007]生成")
    private String differenceOrderMemo;
    @ApiCloudField(value="difference_order_details")
    private List<PurchaseDifferenceOrderDetailVOModel> differenceOrderDetails;
}
