package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.PurchaseOrderBatchReceiveDTOModel;

import java.util.*;

/**
 * updateBatchReceiveOrder_1请求类
 * 供应商直送单收货
 */
public class PurchaseDirectOrderUpdatebranchreceivedRequest implements ApiCloudRequest<PurchaseOrderBatchReceiveDTOModel, Object> {

    private PurchaseOrderBatchReceiveDTOModel bizModel;

    @Override
    public String method() {
        return "POST";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.amazon.purchase.direct.order.updatebranchreceived";
    }

    @Override
    public PurchaseOrderBatchReceiveDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(PurchaseOrderBatchReceiveDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<Object>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<Object>>() {};
    }

}
