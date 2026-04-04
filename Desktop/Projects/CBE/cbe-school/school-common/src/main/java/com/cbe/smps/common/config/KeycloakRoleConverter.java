package com.cbe.smps.common.config;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class KeycloakRoleConverter implements Converter<Jwt, Collection<GrantedAuthority>> {

    private final String clientId;

    public KeycloakRoleConverter(String clientId) {
        this.clientId = clientId;
    }
    @SuppressWarnings("unchecked")
    @Override
    public Collection<GrantedAuthority> convert(Jwt jwt) {
        Map<String, Object> access = jwt.getClaim("resource_access");
        List<GrantedAuthority> authorities = new ArrayList<>();
        if (access != null && access.containsKey(clientId)) {
            Map<String, Object> client = (Map<String, Object>) access.get(clientId);
            List<String> roles = (List<String>) client.get("roles");

            if (roles != null) {
                roles.forEach(role -> authorities.add(new SimpleGrantedAuthority(role)));
            }
        }
        return authorities;
    }
}