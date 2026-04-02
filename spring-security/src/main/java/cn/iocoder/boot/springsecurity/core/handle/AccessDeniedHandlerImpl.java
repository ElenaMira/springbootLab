package cn.iocoder.boot.springsecurity.core.handle;

import cn.iocoder.boot.springsecurity.core.uitl.SecurityUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;

/**
 * 权限不够时的处理方式
 * @author xiaosheng
 */
@Slf4j
public class AccessDeniedHandlerImpl implements AuthenticationEntryPoint {
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException e){
        log.debug("[访问URL({}) 时,用户({})权限不够", request.getRequestURI(), SecurityUtil.getLoginUserId(),e);
    }
}
