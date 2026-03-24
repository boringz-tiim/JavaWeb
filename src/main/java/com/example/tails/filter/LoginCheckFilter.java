package com.example.tails.filter;

import com.alibaba.fastjson2.JSONObject;
import com.example.tails.pojo.Result;
import com.example.tails.utils.JwtUtils;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.io.IOException;
@Slf4j
//@WebFilter(urlPatterns = "/*")
public class LoginCheckFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest req= (HttpServletRequest) servletRequest;
        HttpServletResponse resp= (HttpServletResponse) servletResponse;
        //1.获取请求url
        String url=req.getRequestURL().toString();
        log.info("请求的url:{}",url);
        //2.判断是否包含login，如果包含，说明是登录操作，放行
        if(url.contains("login")){
            log.info("登录操作，放行");
            filterChain.doFilter(servletRequest,servletResponse);
            return ;
        }
        //3.获取请求头中的令牌token
        String jwt=req.getHeader("token");
        //4.判断令牌是否存在，如果不存在，返回错误信息，即未登录
        if(!StringUtils.hasLength(jwt)){
            log.info("请求头token为空，返回未登录的信息");
            Result error=Result.error("NOT_LOGIN");
            //将对象转换为json格式
            String notLogin= JSONObject.toJSONString(error);
            resp.getWriter().write(notLogin);
            //resp HttpServletResponse对象，代表服务器要返回给客户端的响应
            //getWriter获取一个字符输出流，用来输出文本内容
            //write向输出流中写入字符串
            return;

        }
        //5.解析token,如果解析失败，返回错误结果
        try {
            JwtUtils.parseJwt(jwt);
        } catch (Exception e) {//解析失败

            log.info("解析令牌失败，返回未登录错误信息");
            Result error=Result.error("NOT_LOGIN");
            String notLogin=JSONObject.toJSONString(error);
            resp.getWriter().write(notLogin);
            return;
        }
        //6.放行
        log.info("令牌合法，放行");
        filterChain.doFilter(servletRequest,servletResponse);

    }

}
