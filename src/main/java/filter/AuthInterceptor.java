package com.oe.registration.filter;

import com.oe.registration.model.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String uri = request.getRequestURI();
        String contextPath = request.getContextPath();
        String path = uri.substring(contextPath.length());

        // Allow public pages, static assets, and REST API endpoints
        if (path.equals("/") || path.equals("/login") || path.equals("/logout") || path.startsWith("/css/") || path.startsWith("/api/")) {
            return true;
        }

        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;

        // 1. Not logged in -> redirect to login
        if (user == null) {
            response.sendRedirect(contextPath + "/login");
            return false;
        }

        // 2. Student route protection -> block non-students (including ADMIN)
        if (path.startsWith("/student/")) {
            if (!"STUDENT".equalsIgnoreCase(user.getRole())) {
                response.sendRedirect(contextPath + "/admin/dashboard");
                return false;
            }
        }

        // 3. Admin route protection -> block non-admins (including STUDENT)
        if (path.startsWith("/admin/")) {
            if (!"ADMIN".equalsIgnoreCase(user.getRole())) {
                response.sendRedirect(contextPath + "/student/dashboard");
                return false;
            }
        }

        return true;
    }
}