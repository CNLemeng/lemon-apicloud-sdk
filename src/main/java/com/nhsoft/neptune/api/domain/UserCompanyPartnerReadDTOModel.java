package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * UserCompanyPartnerReadDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class UserCompanyPartnerReadDTOModel extends ApiCloudObject {

    @ApiCloudField(value="company_user_id", required=true)
    private Long companyUserId;
}
