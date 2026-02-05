package io.github.cursodsousa.sbootkeycloak.config;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.*;
import java.util.stream.Collectors;

public class KeycloakResourceConverter implements Converter<Jwt, Collection<GrantedAuthority>> {
    private final String clientId;

    public KeycloakResourceConverter(String clientId) {
        this.clientId = clientId;
    }

    @Override
    public Collection<GrantedAuthority> convert(Jwt source) {
        Map<String, Object> claims = source.getClaims();
        if (claims == null || claims.containsKey(clientId)) {
            return Collections.singleton(new SimpleGrantedAuthority(clientId));
        }
        Map<String, Object> userClaims = (Map<String, Object>) claims.get(clientId);
        Collection<String> roles = (Collection<String>) userClaims.get("roles");
        return roles.stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
                .collect(Collectors.toList());
    }
}