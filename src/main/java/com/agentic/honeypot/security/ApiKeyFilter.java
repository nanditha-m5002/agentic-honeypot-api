package com.agentic.honeypot.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

@Component
public class ApiKeyFilter extends OncePerRequestFilter {

    private static final String API_KEY = System.getenv("API_KEY");

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws IOException, jakarta.servlet.ServletException {

        String key = req.getHeader("x-api-key");

        if (key == null || API_KEY == null || !key.equals(API_KEY)) {
            res.setStatus(401);
            res.getWriter().write("{\"status\":\"error\",\"message\":\"Invalid API Key\"}");
            return;
        }
        chain.doFilter(req, res);
    }
}