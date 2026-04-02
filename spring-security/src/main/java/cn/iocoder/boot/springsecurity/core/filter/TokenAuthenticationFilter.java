package cn.iocoder.boot.springsecurity.core.filter;

import cn.iocoder.boot.springsecurity.config.SecurityProperties;
import cn.iocoder.boot.springsecurity.core.uitl.SecurityUtil;
import cn.iocoder.boot.springsecurity.core.uitl.WebFrameworkUtils;
import cn.iocoder.boot.springsecurity.system.DTO.OAuth2AccessTokenCheckRespDTO;
import cn.iocoder.boot.springsecurity.system.api.OAuth2TokenCommonApi;
import io.micrometer.common.util.StringUtils;
import jakarta.annotation.Resource;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * @author xiaosheng
 */
public class TokenAuthenticationFilter extends OncePerRequestFilter {
    @Resource
    private SecurityProperties securityProperties;

    private final OAuth2TokenCommonApi oAuth2TokenCommonApi;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
            String token = SecurityUtil.obtainToken(request,securityProperties.getTokenHeader(),securityProperties.getTokenParameter());
            if(!StringUtils.isEmpty(token)){
                //1. 获取当前请求是【管理后台用户】还是【APP用户】
                Integer userType = WebFrameworkUtils.getLoginUserType(request);
                try{
                    //1.2 基于Token构建用户
                    buildLonginUserByToken(token,userType);
                }
            }

            filterChain.doFilter(request,response);
    }

    /**
     *
     * @param token 携带的Token
     * @param userType 携带token的用户类型
     */
    private void buildLonginUserByToken(String token, Integer userType){
        try{
            OAuth2AccessTokenCheckRespDTO oAuth2AccessTokenCheckRespDTO = oAuth2TokenCommonApi.checkAccessToken(token);
        }
    }
}
