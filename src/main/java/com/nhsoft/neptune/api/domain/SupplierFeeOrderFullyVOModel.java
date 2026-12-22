package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * SupplierFeeOrderFullyVO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class SupplierFeeOrderFullyVOModel extends ApiCloudObject {

    @ApiCloudField(value="supplier_fee_no", example="SF99658990000026")
    private String supplierFeeNo;
    @ApiCloudField(value="branch_num", example="99")
    private Integer branchNum;
    @ApiCloudField(value="supplier_fee_name", example="协议测试")
    private String supplierFeeName;
    @ApiCloudField(value="supplier_num", example="996580172")
    private Integer supplierNum;
    @ApiCloudField(value="supplier_name", example="000000003")
    private String supplierName;
    @ApiCloudField(value="supplier_fee_date", example="2026-11-09 00:00:00")
    private String supplierFeeDate;
    @ApiCloudField(value="supplier_fee_date_from", example="2026-11-09 00:00:00")
    private String supplierFeeDateFrom;
    @ApiCloudField(value="supplier_fee_date_to", example="2026-11-09 00:00:00")
    private String supplierFeeDateTo;
    @ApiCloudField(value="state_code", example="1")
    private Integer stateCode;
    @ApiCloudField(value="state_name", example="制单")
    private String stateName;
    @ApiCloudField(value="supplier_fee_creator", example="admin")
    private String supplierFeeCreator;
    @ApiCloudField(value="supplier_fee_create_time", example="2026-01-01 00:00:00")
    private String supplierFeeCreateTime;
    @ApiCloudField(value="supplier_fee_auditor", example="admin")
    private String supplierFeeAuditor;
    @ApiCloudField(value="supplier_fee_audit_time", example="2026-01-01 00:00:00")
    private String supplierFeeAuditTime;
    @ApiCloudField(value="supplier_fee_memo", example="测试备注")
    private String supplierFeeMemo;
    @ApiCloudField(value="supplier_fee_type", example="固定返点")
    private String supplierFeeType;
    @ApiCloudField(value="supplier_fee_category", example="按含税收退货金额")
    private String supplierFeeCategory;
    @ApiCloudField(value="supplier_fee_item_type", example="指定商品")
    private String supplierFeeItemType;
    @ApiCloudField(value="applied_branch_nums", example="[1]")
    private List<Integer> appliedBranchNums;
    @ApiCloudField(value="supplier_fee_last_editor", example="admin")
    private String supplierFeeLastEditor;
    @ApiCloudField(value="supplier_fee_last_edit_time", example="2026-01-01 00:00:00")
    private String supplierFeeLastEditTime;
    @ApiCloudField(value="supplier_code")
    private String supplierCode;
    @ApiCloudField(value="flow_state_code")
    private Integer flowStateCode;
    @ApiCloudField(value="flow_state_name")
    private String flowStateName;
    @ApiCloudField(value="supplier_fee_by_purchase_unit")
    private Boolean supplierFeeByPurchaseUnit;
    @ApiCloudField(value="auto_audit")
    private Boolean autoAudit;
    @ApiCloudField(value="storehouse_nums")
    private List<Integer> storehouseNums;
    @ApiCloudField(value="applied_branches")
    private List<BranchVOModel> appliedBranches;
    @ApiCloudField(value="applied_storehouses")
    private List<StorehouseVOModel> appliedStorehouses;
    @ApiCloudField(value="supplier_fee_order_detail")
    private SupplierFeeOrderDetailVOModel supplierFeeOrderDetail;
    @ApiCloudField(value="supplier_fee_order_details")
    private List<SupplierFeeOrderDetailVOModel> supplierFeeOrderDetails;
    @ApiCloudField(value="supplier_fee_ladders")
    private List<SupplierFeeLadderVOModel> supplierFeeLadders;
    @ApiCloudField(value="pos_items")
    private List<SupplierFeeItemVOModel> posItems;
}
