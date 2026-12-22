package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.DirectPurchaseReturnVoidDTOModel;

import java.util.*;

/**
 * voidOrder请求类
 * 供应商直退单作废
 */
public class PurchaseDirectReturnCancelRequest implements ApiCloudRequest<DirectPurchaseReturnVoidDTOModel, Object> {

    private DirectPurchaseReturnVoidDTOModel bizModel;

    @Override
    public String method() {
        return "POST";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.amazon.purchase.direct.return.cancel";
    }

    @Override
    public DirectPurchaseReturnVoidDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(DirectPurchaseReturnVoidDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<Object>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<Object>>() {};
    }

}
