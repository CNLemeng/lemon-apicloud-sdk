package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.SupplierFeeOrderReadDTOModel;

import com.nhsoft.neptune.api.domain.SupplierFeeOrderFullyVOModel;

import java.util.*;

/**
 * audit_7请求类
 * 供应商费用协议审核
 */
public class SettlementSupplierfeeorderAuditRequest implements ApiCloudRequest<SupplierFeeOrderReadDTOModel, SupplierFeeOrderFullyVOModel> {

    private SupplierFeeOrderReadDTOModel bizModel;

    @Override
    public String method() {
        return "POST";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.amazon.settlement.supplierfeeorder.audit";
    }

    @Override
    public SupplierFeeOrderReadDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(SupplierFeeOrderReadDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<SupplierFeeOrderFullyVOModel>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<SupplierFeeOrderFullyVOModel>>() {};
    }

}
