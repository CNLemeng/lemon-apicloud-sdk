package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.PointPolicyPageDTOModel;

import java.util.List;
import com.nhsoft.neptune.api.domain.PointPolicyVOModel;

import com.nhsoft.neptune.api.domain.PointPolicyVOModel;

import java.util.*;

/**
 * page请求类
 * 分页查询积分政策
 */
public class RetailPointpolicyFindRequest implements ApiCloudRequest<PointPolicyPageDTOModel, List<PointPolicyVOModel>> {

    private PointPolicyPageDTOModel bizModel;

    @Override
    public String method() {
        return "POST";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.retail.pointpolicy.find";
    }

    @Override
    public PointPolicyPageDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(PointPolicyPageDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<List<PointPolicyVOModel>>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<List<PointPolicyVOModel>>>() {};
    }

}
