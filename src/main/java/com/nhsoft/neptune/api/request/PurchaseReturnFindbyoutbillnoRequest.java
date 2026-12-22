package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.ReturnOrderOutBillNoFindDTOModel;

import java.util.List;
import com.nhsoft.neptune.api.domain.ReturnOrderV2DTOModel;

import com.nhsoft.neptune.api.domain.ReturnOrderV2DTOModel;

import java.util.*;

/**
 * findReturnOrderByOutBillNo请求类
 * 根据外部单号查询采购退货单
 */
public class PurchaseReturnFindbyoutbillnoRequest implements ApiCloudRequest<ReturnOrderOutBillNoFindDTOModel, List<ReturnOrderV2DTOModel>> {

    private ReturnOrderOutBillNoFindDTOModel bizModel;

    @Override
    public String method() {
        return "GET";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.amazon.purchase.return.findbyoutbillno";
    }

    @Override
    public ReturnOrderOutBillNoFindDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(ReturnOrderOutBillNoFindDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<List<ReturnOrderV2DTOModel>>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<List<ReturnOrderV2DTOModel>>>() {};
    }

}
