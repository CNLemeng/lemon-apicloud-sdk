package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * DirectPurchaseReturnConfirmDetailDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class DirectPurchaseReturnConfirmDetailDTOModel extends ApiCloudObject {

    @ApiCloudField(value="detail_num", required=true)
    private Integer detailNum;
    @ApiCloudField(value="item_confirm_return_use_qty", required=true)
    private BigDecimal itemConfirmReturnUseQty;
    @ApiCloudField(value="item_confirm_present_use_qty", required=true)
    private BigDecimal itemConfirmPresentUseQty;
}
