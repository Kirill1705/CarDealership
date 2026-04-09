package ru.vikhrenko.infrastructure.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;
import ru.vikhrenko.core.ports.output.security.RoleManager;
import ru.vikhrenko.core.role.Role;

import java.util.UUID;

@Component
public class RoleManagerImpl implements RoleManager {
    @Override
    public boolean hasRole(String role) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        checkAuth(authentication);
        authentication.getAuthorities().forEach(grantedAuthority -> System.out.println(grantedAuthority.getAuthority()));
        return authentication.getAuthorities()
                .stream()
                .anyMatch(grantedAuthority -> grantedAuthority.getAuthority().equals("ROLE_" + role));
    }

    @Override
    public UUID getUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        checkAuth(authentication);
        if (authentication.getPrincipal() instanceof Jwt jwt) {
            return UUID.fromString(jwt.getClaim("sub"));
        }
        return UUID.randomUUID();
    }

    private void checkAuth(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new SecurityException("user is not autnentificated");
        }
    }
}
