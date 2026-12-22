package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.OutOrderIdDTOModel;

import java.util.*;

/**
 * unAudit_1请求类
 * 调出单反审核
 */
public class ChainOutorderUnauditRequest implements ApiCloudRequest<OutOrderIdDTOModel, Object> {

    private OutOrderIdDTOModel bizModel;

    @Override
    public String method() {
        return "POST";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.amazon.chain.outorder.unaudit";
    }

    @Override
    public OutOrderIdDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(OutOrderIdDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<Object>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<Object>>() {};
    }

}
