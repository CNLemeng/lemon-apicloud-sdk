package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * SupplierFeeOrderUpdateDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class SupplierFeeOrderUpdateDTOModel extends ApiCloudObject {

    @ApiCloudField(value="branch_num", example="99", required=true)
    private Integer branchNum;
    @ApiCloudField(value="supplier_fee_name", required=true)
    private String supplierFeeName;
    @ApiCloudField(value="supplier_num", required=true)
    private Integer supplierNum;
    @ApiCloudField(value="supplier_fee_date", example="2026-12-01 00:00:00", required=true)
    private String supplierFeeDate;
    @ApiCloudField(value="supplier_fee_date_from", example="2026-12-01 00:00:00", required=true)
    private String supplierFeeDateFrom;
    @ApiCloudField(value="supplier_fee_date_to", example="2026-12-31 23:59:59", required=true)
    private String supplierFeeDateTo;
    @ApiCloudField(value="supplier_fee_memo")
    private String supplierFeeMemo;
    @ApiCloudField(value="supplier_fee_type", required=true)
    private String supplierFeeType;
    @ApiCloudField(value="supplier_fee_category", example="按含税收退货金额")
    private String supplierFeeCategory;
    @ApiCloudField(value="supplier_fee_by_purchase_unit")
    private Boolean supplierFeeByPurchaseUnit;
    @ApiCloudField(value="auto_audit")
    private Boolean autoAudit;
    @ApiCloudField(value="applied_branch_nums")
    private List<Integer> appliedBranchNums;
    @ApiCloudField(value="storehouse_nums")
    private List<Integer> storehouseNums;
    @ApiCloudField(value="supplier_fee_order_detail")
    private RebateModel supplierFeeOrderDetail;
    @ApiCloudField(value="supplier_fee_order_details")
    private List<FeeModel> supplierFeeOrderDetails;
    @ApiCloudField(value="supplier_fee_ladders")
    private List<LadderModel> supplierFeeLadders;
    @ApiCloudField(value="supplier_fee_item_type")
    private String supplierFeeItemType;
    @ApiCloudField(value="item_nums")
    private List<Integer> itemNums;
    @ApiCloudField(value="supplier_fee_no", example="SF99658990000027", required=true)
    private String supplierFeeNo;
}
