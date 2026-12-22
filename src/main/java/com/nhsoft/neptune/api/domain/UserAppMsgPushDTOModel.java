package com.nhsoft.neptune.api.domain;

import com.nhsoft.neptune.ApiCloudObject;
import com.nhsoft.neptune.ApiCloudField;

import java.math.BigDecimal;

import java.util.*;

import lombok.Data;

import lombok.EqualsAndHashCode;

/**
 * UserAppMsgPushDTO模型
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class UserAppMsgPushDTOModel extends ApiCloudObject {

    @ApiCloudField(value="company_user_ids", example="[996750001]")
    private List<Long> companyUserIds;
    @ApiCloudField(value="title", example="测试标题")
    private String title;
    @ApiCloudField(value="body")
    private String body;
    @ApiCloudField(value="extra_params")
    private Object extraParams;
    @ApiCloudField(value="type", example="VOICE")
    private String type;
    @ApiCloudField(value="ios_music")
    private String iosMusic;
}
