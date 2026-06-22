package com.example.loggingdemo.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LoggingInterceptor implements HandlerInterceptor {

    private static final Logger logger = LoggerFactory.getLogger(LoggingInterceptor.class);

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 🔥 CRITICAL SAFETY CHECK: If it's H2-Console or Swagger assets, skip intercepting!
        if (!(handler instanceof HandlerMethod)) {
            return true; 
        }

        long startTime = System.currentTimeMillis();
        request.setAttribute("startTime", startTime);

        logger.info("[AUDIT START] Path: {} | Method: {}", request.getRequestURI(), request.getMethod());
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        // 🔥 CRITICAL SAFETY CHECK: Match the preHandle bypass
        if (!(handler instanceof HandlerMethod)) {
            return;
        }

        Long startTime = (Long) request.getAttribute("startTime");
        if (startTime != null) {
            long executeTime = System.currentTimeMillis() - startTime;
            logger.info("[AUDIT END] Path: {} | Status: {} | Execution Time: {}ms", 
                    request.getRequestURI(), response.getStatus(), executeTime);
        }
    }
}