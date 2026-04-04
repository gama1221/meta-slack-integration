package com.cbe.smps.common.responses;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserInformation {
    private Integer id;
    private String session;
    private String firstname;
    private String lastname;
    private String username;
    private String channel;
    private String appVersion;
    private String latitude;
    private String longitude;
    private String deviceId;
    private String deviceModel;
    private List<String> roles;
    private List<Integer> regions;
}
