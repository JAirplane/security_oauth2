package com.jefferson.security_oauth2.service;

import com.jefferson.security_oauth2.common.UserRole;
import com.jefferson.security_oauth2.model.User;
import com.jefferson.security_oauth2.repository.UserRepository;
import com.jefferson.security_oauth2.security.CustomOauth2User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
@Slf4j
public class SocialAppService implements OAuth2UserService<OAuth2UserRequest, OAuth2User> {

    private final UserRepository userRepository;

    @Autowired
    public SocialAppService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {

        OAuth2UserService<OAuth2UserRequest, OAuth2User> delegate = new DefaultOAuth2UserService();
        OAuth2User oAuth2User = delegate.loadUser(userRequest);

        Map<String, Object> attributes = oAuth2User.getAttributes();

        log.debug("User attributes:{}", attributes.toString());

        String githubId = String.valueOf(attributes.get("id"));
        String login = String.valueOf(attributes.get("login"));
        String name = String.valueOf(attributes.get("name"));
        String email = String.valueOf(attributes.get("email"));

        User user = userRepository.findByProviderId(githubId)
                .orElseGet(() -> {
                    User newUser = new User();
                    newUser.setProviderId(githubId);
                    newUser.setLogin(login);
                    newUser.setName(name);
                    newUser.setEmail(email);
                    newUser.setUserRole(UserRole.USER);
                    return userRepository.save(newUser);
                });

        return new CustomOauth2User(user, attributes);
    }
}
