package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.SupplierOtherInoutRefBillFindDTOModel;

import java.util.List;
import com.nhsoft.neptune.api.domain.SupplierOtherInoutDTOModel;

import com.nhsoft.neptune.api.domain.SupplierOtherInoutDTOModel;

import java.util.*;

/**
 * supplierOtherInoutFindByRefBill请求类
 * 根据关联单号查询供应商费用单
 */
public class OtherinoutSupplierFindbyrefbillnoRequest implements ApiCloudRequest<SupplierOtherInoutRefBillFindDTOModel, List<SupplierOtherInoutDTOModel>> {

    private SupplierOtherInoutRefBillFindDTOModel bizModel;

    @Override
    public String method() {
        return "GET";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.amazon.otherinout.supplier.findbyrefbillno";
    }

    @Override
    public SupplierOtherInoutRefBillFindDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(SupplierOtherInoutRefBillFindDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<List<SupplierOtherInoutDTOModel>>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<List<SupplierOtherInoutDTOModel>>>() {};
    }

}
