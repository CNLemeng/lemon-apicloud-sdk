package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.PosClientBalanceReadDTOModel;

import com.nhsoft.neptune.api.domain.PosClientBalanceVOModel;

import java.util.*;

/**
 * clientBalanceRead请求类
 * 客户余额读取
 */
public class BasicClientBalanceReadRequest implements ApiCloudRequest<PosClientBalanceReadDTOModel, PosClientBalanceVOModel> {

    private PosClientBalanceReadDTOModel bizModel;

    @Override
    public String method() {
        return "GET";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.amazon.basic.client.balance.read";
    }

    @Override
    public PosClientBalanceReadDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(PosClientBalanceReadDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<PosClientBalanceVOModel>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<PosClientBalanceVOModel>>() {};
    }

}
