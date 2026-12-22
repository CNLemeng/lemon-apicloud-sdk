package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * UserCompanyPartnerDeleteDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class UserCompanyPartnerDeleteDTOModel extends ApiCloudObject {

    @ApiCloudField(value="company_user_id", required=true)
    private Long companyUserId;
    @ApiCloudField(value="operator_company_user_id")
    private Long operatorCompanyUserId;
    @ApiCloudField(value="allow_delete_self_flag")
    private Boolean allowDeleteSelfFlag;
}
