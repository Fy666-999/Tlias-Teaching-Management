package com.example.filter;

import com.example.util.CurrentHolder;
import com.example.util.JwtContext;
import com.example.util.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
@WebFilter("/*")
public class TokenFilter implements Filter {


    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        //1.获取请求url
        String url = req.getRequestURI().toString();

        //2.判断请求url是否为登录url
        if(url.contains("login")){
            log.info("登录请求,放行");
            chain.doFilter(req, res);
            return;
        }

        //3.获取请求头令牌
        String jwt = req.getHeader("token");

        //4.判断请求头是否携带token,如果不含则返回401
        if(jwt == null || jwt.equals("")) {
            log.info("请求头中无token,返回401");
            res.setStatus(401);
            return;
        }

        //5.验证token,如果验证失败则返回401
        try{
            Claims claims = JwtUtils.parseJwt(jwt);
            CurrentHolder.setCurrentId((Integer)(claims.get("id")));
        }catch(Exception e){
            e.printStackTrace();
            log.info("token验证失败,返回401");
            res.setStatus(401);
            return;
        }

        //6.验证成功,放行
        log.info("令牌验证成功,放行");
        chain.doFilter(req, res);

        //7.释放资源
        CurrentHolder.remove();
        JwtContext.remove();
    }
}
