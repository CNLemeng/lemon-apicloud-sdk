package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.SupplierFeeOrderSaveDTOModel;

import com.nhsoft.neptune.api.domain.SupplierFeeOrderFullyVOModel;

import java.util.*;

/**
 * save_20请求类
 * 供应商费用协议新增
 */
public class SettlementSupplierfeeorderSaveRequest implements ApiCloudRequest<SupplierFeeOrderSaveDTOModel, SupplierFeeOrderFullyVOModel> {

    private SupplierFeeOrderSaveDTOModel bizModel;

    @Override
    public String method() {
        return "POST";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.amazon.settlement.supplierfeeorder.save";
    }

    @Override
    public SupplierFeeOrderSaveDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(SupplierFeeOrderSaveDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<SupplierFeeOrderFullyVOModel>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<SupplierFeeOrderFullyVOModel>>() {};
    }

}
