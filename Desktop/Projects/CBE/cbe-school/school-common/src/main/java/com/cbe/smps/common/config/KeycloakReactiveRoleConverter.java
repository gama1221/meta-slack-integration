package com.cbe.smps.common.config;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Reactive converter for Keycloak roles to be used with WebFlux Security.
 * Converts JWT to Authentication Token with roles.
 *
 * Usage in microservices:
 * <pre>
 * @Bean
 * public Converter<Jwt, Mono<AbstractAuthenticationToken>> keycloakRoleConverter(
 *         @Value("${security.keycloak.client-id}") String clientId) {
 *     return new KeycloakReactiveRoleConverter(clientId);
 * }
 * </pre>
 */
//public class KeycloakReactiveRoleConverter implements Converter<Jwt, Mono<AbstractAuthenticationToken>> {
//
//    private final String clientId;
//
//    public KeycloakReactiveRoleConverter(String clientId) {
//        this.clientId = clientId;
//    }
//
//    @SuppressWarnings("unchecked")
//    @Override
//    public Mono<AbstractAuthenticationToken> convert(Jwt jwt) {
//        return Mono.fromSupplier(() -> {
//            List<GrantedAuthority> authorities = new ArrayList<>();
//
//            Map<String, Object> resourceAccess = jwt.getClaim("resource_access");
//
//            if (resourceAccess != null && resourceAccess.containsKey(clientId)) {
//                Map<String, Object> client = (Map<String, Object>) resourceAccess.get(clientId);
//                List<String> roles = (List<String>) client.get("roles");
//
//                if (roles != null) {
//                    roles.forEach(role -> authorities.add(new SimpleGrantedAuthority(role)));
//                }
//            }
//
//            return new JwtAuthenticationToken(jwt, authorities);
//        });
//    }
//}
/**
 * Reactive converter for Keycloak roles for WebFlux Security.
 * Extracts both realm roles and client roles from JWT token.
 */
public class KeycloakReactiveRoleConverter implements Converter<Jwt, Mono<AbstractAuthenticationToken>> {

    private final String clientId;
    private final boolean includeRealmRoles;
    private final boolean includeClientRoles;

    public KeycloakReactiveRoleConverter(String clientId) {
        this(clientId, true, true);
    }

    public KeycloakReactiveRoleConverter(String clientId, boolean includeRealmRoles, boolean includeClientRoles) {
        this.clientId = clientId;
        this.includeRealmRoles = includeRealmRoles;
        this.includeClientRoles = includeClientRoles;
    }

    @SuppressWarnings("unchecked")
    @Override
    public Mono<AbstractAuthenticationToken> convert(Jwt jwt) {
        return Mono.fromSupplier(() -> {
            List<GrantedAuthority> authorities = new ArrayList<>();

            // 1. Extract REALM ROLES (global roles)
            if (includeRealmRoles) {
                Map<String, Object> realmAccess = jwt.getClaim("realm_access");
                if (realmAccess != null && realmAccess.containsKey("roles")) {
                    List<String> realmRoles = (List<String>) realmAccess.get("roles");
                    if (realmRoles != null && !realmRoles.isEmpty()) {
                        authorities.addAll(realmRoles.stream()
                                .map(role -> new SimpleGrantedAuthority(role))
                                .collect(Collectors.toList()));
                    }
                } else {
                    System.out.println("No realm_access roles found");
                }
            }

            // 2. Extract CLIENT ROLES (client-specific roles)
            if (includeClientRoles) {
                Map<String, Object> resourceAccess = jwt.getClaim("resource_access");
                if (resourceAccess != null && resourceAccess.containsKey(clientId)) {
                    Map<String, Object> client = (Map<String, Object>) resourceAccess.get(clientId);
                    if (client != null && client.containsKey("roles")) {
                        List<String> clientRoles = (List<String>) client.get("roles");
                        if (clientRoles != null && !clientRoles.isEmpty()) {
                            authorities.addAll(clientRoles.stream()
                                    .map(role -> new SimpleGrantedAuthority(role))
                                    .collect(Collectors.toList()));
                        }
                    }
                } else {
                    System.out.println("No resource_access roles found for client: " + clientId);
                }
            }

            // 3. Also extract roles from any other clients if needed
            Map<String, Object> resourceAccess = jwt.getClaim("resource_access");
            if (resourceAccess != null) {
                resourceAccess.forEach((client, clientAccess) -> {
                    if (!client.equals(clientId)) {
                        Map<String, Object> clientMap = (Map<String, Object>) clientAccess;
                        if (clientMap.containsKey("roles")) {
                            List<String> otherRoles = (List<String>) clientMap.get("roles");
                            if (otherRoles != null) {
                                authorities.addAll(otherRoles.stream()
                                        .map(role -> new SimpleGrantedAuthority(role + "_" + client))
                                        .collect(Collectors.toList()));
                            }
                        }
                    }
                });
            }
            return new JwtAuthenticationToken(jwt, authorities);
        });
    }
}