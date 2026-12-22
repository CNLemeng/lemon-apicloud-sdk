package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.PointPolicyIdDTOModel;

import java.util.*;

/**
 * delete_5请求类
 * 删除积分政策
 */
public class RetailPointpolicyDeleteRequest implements ApiCloudRequest<PointPolicyIdDTOModel, Object> {

    private PointPolicyIdDTOModel bizModel;

    @Override
    public String method() {
        return "POST";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.retail.pointpolicy.delete";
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
    public TypeReference<ApiCloudResponse<Object>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<Object>>() {};
    }

}
