package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.CardSettlementIdDTOModel;

import com.nhsoft.neptune.api.domain.CardSettlementVOModel;

import java.util.*;

/**
 * read_33请求类
 * 会员卡结算单读取
 */
public class SettlementCardReadRequest implements ApiCloudRequest<CardSettlementIdDTOModel, CardSettlementVOModel> {

    private CardSettlementIdDTOModel bizModel;

    @Override
    public String method() {
        return "GET";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.amazon.settlement.card.read";
    }

    @Override
    public CardSettlementIdDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(CardSettlementIdDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<CardSettlementVOModel>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<CardSettlementVOModel>>() {};
    }

}
