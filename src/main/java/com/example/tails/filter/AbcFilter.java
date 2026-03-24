package com.example.tails.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;

import java.io.IOException;
//@WebFilter(urlPatterns = "/*")
public class AbcFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("abc 拦截到请求...放行前逻辑");
        filterChain.doFilter(servletRequest,servletResponse);
        System.out.println("abs 拦截到请求...放行后逻辑");
    }
}
