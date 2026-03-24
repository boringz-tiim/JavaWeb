package com.example.tails.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

public class JwtUtils {

    // 密钥至少32字节
    private static final String SIGN_KEY_STRING = "itheimaitheimaitheimaitheima12345678";  // 32+ 字节
    private static final Long EXPIRE = 43200000L;  // 12小时

    // 获取 SecretKey 对象
    private static SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(SIGN_KEY_STRING.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 生成JWT令牌（现代版本）
     * @param claims JWT第二部分负载 payload 中存储的内容
     * @return JWT字符串
     */
    public static String generateJwt(Map<String, Object> claims) {
        return Jwts.builder()
                .claims(claims)                                    // 设置载荷
                .expiration(new Date(System.currentTimeMillis() + EXPIRE))  // 设置过期时间
                .signWith(getSecretKey())                          // 使用 SecretKey 签名
                .compact();
    }

    /**
     * 解析JWT令牌（现代版本）
     * @param jwt JWT令牌
     * @return JWT第二部分负载 payload 中存储的内容
     */
    public static Claims parseJwt(String jwt) {
        return Jwts.parser()
                .verifyWith(getSecretKey())        // 验证签名
                .build()                           // 构建解析器
                .parseSignedClaims(jwt)            // 解析JWT
                .getPayload();                     // 获取Claims
    }
}