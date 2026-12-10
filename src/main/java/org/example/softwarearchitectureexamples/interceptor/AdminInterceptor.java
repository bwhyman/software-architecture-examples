package org.example.softwarearchitectureexamples.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.example.softwarearchitectureexamples.entity.User;
import org.example.softwarearchitectureexamples.exception.Code;
import org.example.softwarearchitectureexamples.exception.XException;
import org.example.softwarearchitectureexamples.vo.RequestAttributeConst;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AdminInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        var role = request.getAttribute(RequestAttributeConst.ROLE);
        if(!User.ADMIN.equals(role)) {
            throw XException.builder().code(Code.FORBIDDEN).build();
        }
        return true;
    }
}
