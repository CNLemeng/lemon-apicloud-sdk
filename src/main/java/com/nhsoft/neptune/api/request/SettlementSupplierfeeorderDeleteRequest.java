package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.SupplierFeeOrderReadDTOModel;

import java.util.*;

/**
 * delete_12请求类
 * 供应商费用协议删除
 */
public class SettlementSupplierfeeorderDeleteRequest implements ApiCloudRequest<SupplierFeeOrderReadDTOModel, Object> {

    private SupplierFeeOrderReadDTOModel bizModel;

    @Override
    public String method() {
        return "POST";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.amazon.settlement.supplierfeeorder.delete";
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
    public TypeReference<ApiCloudResponse<Object>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<Object>>() {};
    }

}
