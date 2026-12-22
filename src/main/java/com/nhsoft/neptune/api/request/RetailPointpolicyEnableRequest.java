package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.PointPolicyOperateDTOModel;

import java.util.*;

/**
 * enable请求类
 * 生效积分政策
 */
public class RetailPointpolicyEnableRequest implements ApiCloudRequest<PointPolicyOperateDTOModel, Object> {

    private PointPolicyOperateDTOModel bizModel;

    @Override
    public String method() {
        return "POST";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.retail.pointpolicy.enable";
    }

    @Override
    public PointPolicyOperateDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(PointPolicyOperateDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<Object>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<Object>>() {};
    }

}
