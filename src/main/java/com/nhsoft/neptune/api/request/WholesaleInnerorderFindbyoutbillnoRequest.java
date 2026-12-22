package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.WholesaleInnerOrderFindByOutBillNoDTOModel;

import java.util.List;
import com.nhsoft.neptune.api.domain.WholesaleInnerOrderVOModel;

import com.nhsoft.neptune.api.domain.WholesaleInnerOrderVOModel;

import java.util.*;

/**
 * findByOutBillNo请求类
 * 根据外部单号查询售后申请单
 */
public class WholesaleInnerorderFindbyoutbillnoRequest implements ApiCloudRequest<WholesaleInnerOrderFindByOutBillNoDTOModel, List<WholesaleInnerOrderVOModel>> {

    private WholesaleInnerOrderFindByOutBillNoDTOModel bizModel;

    @Override
    public String method() {
        return "GET";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.amazon.wholesale.innerorder.findbyoutbillno";
    }

    @Override
    public WholesaleInnerOrderFindByOutBillNoDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(WholesaleInnerOrderFindByOutBillNoDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<List<WholesaleInnerOrderVOModel>>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<List<WholesaleInnerOrderVOModel>>>() {};
    }

}
