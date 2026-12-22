package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * WholesaleBookShipmentStatusUpdateDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class WholesaleBookShipmentStatusUpdateDTOModel extends ApiCloudObject {

    @ApiCloudField(value="wholesale_book_fid", required=true)
    private String wholesaleBookFid;
    @ApiCloudField(value="wholesale_book_shipment_status", required=true)
    private String wholesaleBookShipmentStatus;
}
