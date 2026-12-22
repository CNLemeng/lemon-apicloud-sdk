package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.SupplierFeeOrderUpdateDTOModel;

import com.nhsoft.neptune.api.domain.SupplierFeeOrderFullyVOModel;

import java.util.*;

/**
 * update_19请求类
 * 供应商费用协议修改
 */
public class SettlementSupplierfeeorderUpdateRequest implements ApiCloudRequest<SupplierFeeOrderUpdateDTOModel, SupplierFeeOrderFullyVOModel> {

    private SupplierFeeOrderUpdateDTOModel bizModel;

    @Override
    public String method() {
        return "POST";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.amazon.settlement.supplierfeeorder.update";
    }

    @Override
    public SupplierFeeOrderUpdateDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(SupplierFeeOrderUpdateDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<SupplierFeeOrderFullyVOModel>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<SupplierFeeOrderFullyVOModel>>() {};
    }

}
