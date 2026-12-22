package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.PurchaseDifferenceOrderReadDTOModel;

import com.nhsoft.neptune.api.domain.PurchaseDifferenceOrderVOModel;

import java.util.*;

/**
 * read_36请求类
 * 采购差异单读取
 */
public class PurchaseDifferenceOrderReadRequest implements ApiCloudRequest<PurchaseDifferenceOrderReadDTOModel, PurchaseDifferenceOrderVOModel> {

    private PurchaseDifferenceOrderReadDTOModel bizModel;

    @Override
    public String method() {
        return "GET";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.amazon.purchase.difference.order.read";
    }

    @Override
    public PurchaseDifferenceOrderReadDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(PurchaseDifferenceOrderReadDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<PurchaseDifferenceOrderVOModel>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<PurchaseDifferenceOrderVOModel>>() {};
    }

}
