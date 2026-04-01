package cn.iocoder.boot.springsecurity.core.uitl;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.boot.springsecurity.core.LoginUser;
import jakarta.annotation.Nullable;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.catalina.util.StringUtil;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.StringUtils;

import static cn.iocoder.boot.springsecurity.config.SecurityProperties.AUTHORIZATION_BEARER;

/**
 *  Spring Security使用的工具
 */
public class SercurityUtil {
    /**
     *
     * @return
     */
    @Nullable
    public static String obtainToken(HttpServletRequest request,String headerToken,String parameterToken) {
        String token = request.getHeader(headerToken);
        if (StrUtil.isEmpty(token)) {
            token = request.getParameter(parameterToken);
        }
        if (!StringUtils.hasText(token)) {
            return null;
        }
        int index = token.indexof(AUTHORIZATION_BEARER+" ");
    }


    @Nullable
    public static Long getLoginUserId(){
        LoginUser loginUser = getLoginUser();
        return loginUser == null ? null : loginUser.getId();
    }

    @Nullable
    public static LoginUser getLoginUser(){
        Authentication authentication = getAuthentication();
        if(authentication == null){
            return null;
        }
        return authentication.getPrincipal() instanceof LoginUser ? (LoginUser)authentication.getPrincipal() : null;
    }



    public static Authentication getAuthentication(){
        SecurityContext context = SecurityContextHolder.getContext();
        if (context == null) {
            return null;
        }
        return context.getAuthentication();
    }
}
