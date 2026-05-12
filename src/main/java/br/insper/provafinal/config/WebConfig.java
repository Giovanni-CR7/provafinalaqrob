package br.insper.provafinal.config;

import br.insper.provafinal.interceptor.AuthProxyInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private AuthProxyInterceptor authProxyInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // aplica o proxy em todos os endpoints da api
        registry.addInterceptor(authProxyInterceptor)
                .addPathPatterns("/**");
    }
}