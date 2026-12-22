package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.PointPolicySaveDTOModel;

import com.nhsoft.neptune.api.domain.PointPolicyVOModel;

import java.util.*;

/**
 * save_12请求类
 * 保存积分政策
 */
public class RetailPointpolicySaveRequest implements ApiCloudRequest<PointPolicySaveDTOModel, PointPolicyVOModel> {

    private PointPolicySaveDTOModel bizModel;

    @Override
    public String method() {
        return "POST";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.retail.pointpolicy.save";
    }

    @Override
    public PointPolicySaveDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(PointPolicySaveDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<PointPolicyVOModel>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<PointPolicyVOModel>>() {};
    }

}
