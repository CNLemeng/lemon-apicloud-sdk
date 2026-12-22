package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.PointPolicyIdDTOModel;

import com.nhsoft.neptune.api.domain.PointPolicyVOModel;

import java.util.*;

/**
 * read_25请求类
 * 读取积分政策
 */
public class RetailPointpolicyReadRequest implements ApiCloudRequest<PointPolicyIdDTOModel, PointPolicyVOModel> {

    private PointPolicyIdDTOModel bizModel;

    @Override
    public String method() {
        return "GET";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.retail.pointpolicy.read";
    }

    @Override
    public PointPolicyIdDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(PointPolicyIdDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<PointPolicyVOModel>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<PointPolicyVOModel>>() {};
    }

}
