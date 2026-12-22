package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.DirectPurchaseReturnConfirmDTOModel;

import java.util.*;

/**
 * confirmReturn请求类
 * 供应商直退单确认退货
 */
public class PurchaseDirectReturnUpdatebranchreceivedRequest implements ApiCloudRequest<DirectPurchaseReturnConfirmDTOModel, Object> {

    private DirectPurchaseReturnConfirmDTOModel bizModel;

    @Override
    public String method() {
        return "POST";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.amazon.purchase.direct.return.updatebranchreceived";
    }

    @Override
    public DirectPurchaseReturnConfirmDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(DirectPurchaseReturnConfirmDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<Object>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<Object>>() {};
    }

}
