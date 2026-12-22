package com.nhsoft.neptune.api.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.nhsoft.neptune.ApiCloudRequest;
import com.nhsoft.neptune.ApiCloudResponse;
import com.nhsoft.neptune.api.domain.AmaAssembleSplitOutBillNoFindDTOModel;

import java.util.List;
import com.nhsoft.neptune.api.domain.AssembleSplitVOModel;

import com.nhsoft.neptune.api.domain.AssembleSplitVOModel;

import java.util.*;

/**
 * findByOutBillNo_1请求类
 * 根据外部单号查询售后组合拆分单
 */
public class InventoryAssembleSplitFindbyoutbillnoRequest implements ApiCloudRequest<AmaAssembleSplitOutBillNoFindDTOModel, List<AssembleSplitVOModel>> {

    private AmaAssembleSplitOutBillNoFindDTOModel bizModel;

    @Override
    public String method() {
        return "GET";
    }

    @Override
    public String getApiMethodName() {
        return "/nhsoft.amazon.inventory.assemble.split.findbyoutbillno";
    }

    @Override
    public AmaAssembleSplitOutBillNoFindDTOModel getBizModel() {
        return bizModel;
    }

    @Override
    public void setBizModel(AmaAssembleSplitOutBillNoFindDTOModel bizModel) {
        this.bizModel = bizModel;
    }

    @Override
    public TypeReference<ApiCloudResponse<List<AssembleSplitVOModel>>> getResponseTypeReference() {
        return new TypeReference<ApiCloudResponse<List<AssembleSplitVOModel>>>() {};
    }

}
