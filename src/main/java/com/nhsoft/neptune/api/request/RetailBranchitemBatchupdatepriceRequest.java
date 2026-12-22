package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.BranchItemPriceBatchUpdateDTOModel;

import java.util.*;

/**
 * branchUpdateBranchItemPrice请求类
 * 门店零售价查询
 */
public class RetailBranchitemBatchupdatepriceRequest implements ApiCloudRequest<BranchItemPriceBatchUpdateDTOModel, Object> {

    private BranchItemPriceBatchUpdateDTOModel bizModel;

    @Override
    public String method() {
        return "POST";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.retail.branchitem.batchupdateprice";
    }

    @Override
    public BranchItemPriceBatchUpdateDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(BranchItemPriceBatchUpdateDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<Object>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<Object>>() {};
    }

}
