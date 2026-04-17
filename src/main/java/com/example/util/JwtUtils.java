package com.example.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.Map;

/**
 * JWT 工具类
 * 用于生成和解析 JWT Token
 */
public class JwtUtils {

    // 签名密钥（与测试类保持一致）
    private static final String SECRET_KEY = "aXRjYXN0";

    /**
     * 生成 JWT Token
     *
     * @param claims    自定义声明数据（如用户ID、用户名等）
     * @param expireHours 过期时间（小时）
     * @return JWT Token 字符串
     */
    public static String generateJwt(Map<String, Object> claims, Integer expireHours) {
        return Jwts.builder()
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)  // 设置签名算法和密钥
                .addClaims(claims)                                // 添加自定义声明
                .setExpiration(new Date(System.currentTimeMillis() + expireHours * 3600 * 1000))  // 设置过期时间
                .compact();                                       // 生成 JWT
    }

    /**
     * 解析 JWT Token
     *
     * @param jwt JWT Token 字符串
     * @return Claims 对象，包含所有声明数据
     * @throws Exception 如果 Token 无效、过期或签名验证失败
     */
    public static Claims parseJwt(String jwt) throws Exception {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)  // 设置签名密钥
                .parseClaimsJws(jwt)        // 解析并验证 JWT
                .getBody();                 // 获取 Payload
    }
}
