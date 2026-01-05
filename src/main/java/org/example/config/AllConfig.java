package org.example.config;


import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class AllConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new Login_Interceptorr())
                .addPathPatterns("/**")
                .excludePathPatterns("/login.html","/js/**","/img/**"
                        ,"/layui/**","/User/login","/error","/favicon.ico");
        WebMvcConfigurer.super.addInterceptors(registry);
    }
}
