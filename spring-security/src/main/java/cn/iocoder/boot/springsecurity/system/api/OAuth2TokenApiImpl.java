package cn.iocoder.boot.springsecurity.system.service;

import cn.iocoder.boot.springsecurity.system.DTO.OAuth2AccessTokenCheckRespDTO;
import cn.iocoder.boot.springsecurity.system.OAuth2TokenCommonApi;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

/**
 * @author xiaosheng
 */
@Service
public class OAuth2TokenApiImpl implements OAuth2TokenCommonApi {

    @Resource
    private OAuth2TokenService oauth2TokenService;
    @Override
    public OAuth2AccessTokenCheckRespDTO checkAccessToken(String accessToken) {

    }
}
