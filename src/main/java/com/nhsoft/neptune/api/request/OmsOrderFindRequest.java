package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.OmsOrderFindDTOModel;

import java.util.List;
import com.nhsoft.neptune.api.domain.MixOmsOrderVOModel;

import com.nhsoft.neptune.api.domain.MixOmsOrderVOModel;

import java.util.*;

/**
 * find_28请求类
 * oms销售订单查询
 */
public class OmsOrderFindRequest implements ApiCloudRequest<OmsOrderFindDTOModel, List<MixOmsOrderVOModel>> {

    private OmsOrderFindDTOModel bizModel;

    @Override
    public String method() {
        return "POST";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.oms.order.find";
    }

    @Override
    public OmsOrderFindDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(OmsOrderFindDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<List<MixOmsOrderVOModel>>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<List<MixOmsOrderVOModel>>>() {};
    }

}
