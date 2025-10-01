package com.jefferson.security_oauth2.security;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AbstractAuthenticationFailureEvent;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.security.authentication.event.LogoutSuccessEvent;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Component
public class SecurityEventListener {

    @EventListener
    public void handleAuthenticationSuccess(AuthenticationSuccessEvent event) {
        Authentication auth = event.getAuthentication();
        if (auth.getPrincipal() instanceof OAuth2User oauthUser) {
            log.info("AUTHENTICATION SUCCESS - User: {} ({}), Authorities: {}",
                    oauthUser.getAttribute("name"),
                    oauthUser.getAttribute("login"),
                    auth.getAuthorities());
        }
    }

    @EventListener
    public void handleLogoutSuccess(LogoutSuccessEvent event) {
        Authentication auth = event.getAuthentication();
        if (auth != null) {
            log.info("LOGOUT SUCCESS - User: {}, Time: {}",
                    auth.getName(), LocalDateTime.now());
        }
    }

    @EventListener
    public void handleAuthenticationFailure(AbstractAuthenticationFailureEvent event) {
        log.warn("AUTHENTICATION FAILED - Exception: {}, User: {}",
                event.getException().getClass().getSimpleName(),
                event.getAuthentication().getName());
    }
}
