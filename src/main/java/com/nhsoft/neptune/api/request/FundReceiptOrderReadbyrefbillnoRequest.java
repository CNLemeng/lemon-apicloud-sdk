package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.ReceiptOrderByRefBillNoDTOModel;

import com.nhsoft.neptune.api.domain.ReceiptPaymentDetailVOModel;

import java.util.*;

/**
 * readByRefBillNo请求类
 * 根据关联单号查询付款详情
 */
public class FundReceiptOrderReadbyrefbillnoRequest implements ApiCloudRequest<ReceiptOrderByRefBillNoDTOModel, ReceiptPaymentDetailVOModel> {

    private ReceiptOrderByRefBillNoDTOModel bizModel;

    @Override
    public String method() {
        return "GET";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.fund.receipt.order.readbyrefbillno";
    }

    @Override
    public ReceiptOrderByRefBillNoDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(ReceiptOrderByRefBillNoDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<ReceiptPaymentDetailVOModel>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<ReceiptPaymentDetailVOModel>>() {};
    }

}
