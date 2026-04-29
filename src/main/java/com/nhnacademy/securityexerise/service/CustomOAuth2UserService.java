package com.nhnacademy.securityexerise.service;

import com.nhnacademy.securityexerise.model.AuthUser;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

      @Override
      public OAuth2User loadUser(OAuth2UserRequest req) {
          OAuth2User oauthUser = super.loadUser(req);
          return new AuthUser(oauthUser);
      }
}