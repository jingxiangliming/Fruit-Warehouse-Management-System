package org.example.config;

import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Login_Interceptorr implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //System.out.println(request.getRequestURL());
        if(request.getSession().getAttribute("user")==null){
            response.sendRedirect("/login.html");
            return false;
        }
        return HandlerInterceptor.super.preHandle(request, response, handler);
    }
}
