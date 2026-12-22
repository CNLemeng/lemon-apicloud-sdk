package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.PurchaseDifferenceOrderFindDTOModel;

import java.util.List;
import com.nhsoft.neptune.api.domain.PurchaseDifferenceOrderVOModel;

import com.nhsoft.neptune.api.domain.PurchaseDifferenceOrderVOModel;

import java.util.*;

/**
 * find_42请求类
 * 采购差异单查询
 */
public class PurchaseDifferenceOrderFindRequest implements ApiCloudRequest<PurchaseDifferenceOrderFindDTOModel, List<PurchaseDifferenceOrderVOModel>> {

    private PurchaseDifferenceOrderFindDTOModel bizModel;

    @Override
    public String method() {
        return "POST";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.amazon.purchase.difference.order.find";
    }

    @Override
    public PurchaseDifferenceOrderFindDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(PurchaseDifferenceOrderFindDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<List<PurchaseDifferenceOrderVOModel>>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<List<PurchaseDifferenceOrderVOModel>>>() {};
    }

}
