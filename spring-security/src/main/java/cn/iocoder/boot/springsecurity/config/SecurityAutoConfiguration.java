package cn.iocoder.boot.springsecurity.config;


import cn.iocoder.boot.springsecurity.core.handle.AccessDeniedHandlerImpl;
import cn.iocoder.boot.springsecurity.core.handle.AuthenticationEntryPointImpl;
import jakarta.annotation.Resource;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;

/**
 * @author xiaosheng
 */
@Configuration
@EnableConfigurationProperties({SecurityProperties.class,WebProperties.class})
public class SecurityAutoConfiguration {
    @Resource
    private SecurityProperties securityProperties;

    @Bean
    public AuthenticationEntryPoint authenticationEntryPoint(){return new AuthenticationEntryPointImpl();}

    @Bean
    public AccessDeniedHandlerImpl accessDeniedHandler(){return new AccessDeniedHandlerImpl();}

    @Bean
    public PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder(securityProperties.getPasswordEncoderLength());}

    @Bean
    public TokenA


}
