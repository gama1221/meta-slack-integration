package com.cbe.smps.common.models;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ActiveUser {
    private Integer id;
    private String session;
    private String fullName;
    private String username;
    private String channel;
    private String appVersion;
    private String latitude;
    private String longitude;
    private String deviceId;
    private String deviceModel;
    private Set<String> roles;
    private Set<Integer> regions;
}

