package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * PosItemSupplierDTO模型
 * 新增商品供货关系
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PosItemSupplierDTOModel extends ApiCloudObject {

    @ApiCloudField(value="当前账套下的有效供应商编号", example="123", required=true)
    private Integer supplierNum;
    @ApiCloudField(value="合同单据号，须为所选供应商已审核且未过期的合同", example="HT001")
    private String supplierAgreementNo;
    @ApiCloudField(value="经营方式，商超必填（购销、联营、代销），选择合同后以合同明细为准。非商超取商品经营方式", example="购销")
    private String managementStyleType;
    @ApiCloudField(value="是否主供应商，省略或传 null 默认为 true，仅商超可设为 false", example="true")
    private Boolean storeItemSupplierDefault;
    @ApiCloudField(value="约定价格", example="18.5")
    private BigDecimal storeItemSupplierCost;
    @ApiCloudField(value="正价扣率，10% 传 0.10", example="0.1")
    private BigDecimal grossRate;
    @ApiCloudField(value="特价扣率，8% 传 0.08", example="0.08")
    private BigDecimal specialGrossRate;
    @ApiCloudField(value="批发扣率，6% 传 0.06", example="0.06")
    private BigDecimal wholesaleGrossRate;
    @ApiCloudField(value="起订量", example="5")
    private BigDecimal minimumOrderQuantity;
}
