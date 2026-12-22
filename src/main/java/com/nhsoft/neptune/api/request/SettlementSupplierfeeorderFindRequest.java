package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.SupplierFeeOrderFindDTOModel;

import java.util.List;
import com.nhsoft.neptune.api.domain.SupplierFeeOrderVOModel;

import com.nhsoft.neptune.api.domain.SupplierFeeOrderVOModel;

import java.util.*;

/**
 * find_37请求类
 * 供应商费用协议查询
 */
public class SettlementSupplierfeeorderFindRequest implements ApiCloudRequest<SupplierFeeOrderFindDTOModel, List<SupplierFeeOrderVOModel>> {

    private SupplierFeeOrderFindDTOModel bizModel;

    @Override
    public String method() {
        return "POST";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.amazon.settlement.supplierfeeorder.find";
    }

    @Override
    public SupplierFeeOrderFindDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(SupplierFeeOrderFindDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<List<SupplierFeeOrderVOModel>>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<List<SupplierFeeOrderVOModel>>>() {};
    }

}
