package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.UserCompanyPartnerReadDTOModel;

import com.nhsoft.neptune.api.domain.UserCompanyPartnerVOModel;

import java.util.*;

/**
 * readPartner请求类
 * 合作伙伴用户读取
 */
public class UsercenterBasicPartnerReadRequest implements ApiCloudRequest<UserCompanyPartnerReadDTOModel, UserCompanyPartnerVOModel> {

    private UserCompanyPartnerReadDTOModel bizModel;

    @Override
    public String method() {
        return "GET";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.usercenter.basic.partner.read";
    }

    @Override
    public UserCompanyPartnerReadDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(UserCompanyPartnerReadDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<UserCompanyPartnerVOModel>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<UserCompanyPartnerVOModel>>() {};
    }

}
