package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.UserCompanyPartnerDeleteDTOModel;

import java.util.*;

/**
 * deletePartner请求类
 * 合作伙伴用户删除
 */
public class UsercenterBasicPartnerDeleteRequest implements ApiCloudRequest<UserCompanyPartnerDeleteDTOModel, Object> {

    private UserCompanyPartnerDeleteDTOModel bizModel;

    @Override
    public String method() {
        return "POST";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.usercenter.basic.partner.delete";
    }

    @Override
    public UserCompanyPartnerDeleteDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(UserCompanyPartnerDeleteDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<Object>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<Object>>() {};
    }

}
