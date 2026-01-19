package com.studentmanagement.interceptor;

import com.studentmanagement.entity.User;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * 登录拦截器
 * 拦截未登录用户访问需要认证的页面
 */
@Component
public class LoginInterceptor implements HandlerInterceptor {
    
    /**
     * 在请求处理之前进行拦截
     * @return true-放行，false-拦截
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 获取Session中的用户信息
        HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute("currentUser");
        
        // 判断用户是否已登录
        if (currentUser != null) {
            // 已登录，放行
            return true;
        }
        
        // 未登录，重定向到登录页面
        response.sendRedirect(request.getContextPath() + "/login");
        return false;
    }
}
