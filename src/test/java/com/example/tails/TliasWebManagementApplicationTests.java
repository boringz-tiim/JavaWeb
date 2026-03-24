package com.example.tails;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.Test;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

class TliasWebManagementApplicationTests {

    // 定义密钥常量（统一使用）
    private static final String SECRET_KEY_STRING = "itheimaitheimaitheimaitheimaitheimaitheimaitheimaitheimaitheimaitheimaitheimaitheima";

    // 获取 SecretKey 对象
    private SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY_STRING.getBytes(StandardCharsets.UTF_8));
    }

    @Test
    public void testUuid() {
        for (int i = 0; i < 1000; i++) {
            String uuid = UUID.randomUUID().toString();
            System.out.println(uuid);
        }
    }

//    @Test
//    public void testGenJwt() {
//        Map<String, Object> claims = new HashMap<>();
//        claims.put("id", 1);
//        claims.put("name", "tom");
//
//        // 新版本生成 JWT 语法
//        String jwt = Jwts.builder()
//                .claims(claims)                    // 设置载荷（新版本方法）
//                .expiration(new Date(System.currentTimeMillis() + 3600 * 1000))  // 1小时后过期
//                .signWith(getSecretKey())          // 使用 SecretKey 签名
//                .compact();
//
//        System.out.println("生成的 JWT: " + jwt);
//    }
//
//    /**
//     * 解析 JWT（新版本语法）
//     */
//    @Test
//    public void testParseJwt() {
//        // 先生成一个新的 JWT（运行 testGenJwt 获取）
//        String jwt = "eyJhbGciOiJIUzUxMiJ9.eyJuYW1lIjoidG9tIiwiaWQiOjEsImV4cCI6MTc3NDA5NDE1M30.hHswAje9ZWftWhu97Sbx7zu6L3xd8PbN2j5YIwQmysqPx3tPgWWJqK1he71UEfQ4iCLac_zoEtl8--JgLIoZKw";
//
//        // 新版本解析语法
//        Claims claims = Jwts.parser()
//                .verifyWith(getSecretKey())        // 验证签名
//                .build()                           // 构建解析器
//                .parseSignedClaims(jwt)            // 解析 JWT
//                .getPayload();                     // 获取 Claims
//
//        System.out.println("解析结果: " + claims);
//        System.out.println("id: " + claims.get("id"));
//        System.out.println("name: " + claims.get("name"));
//        System.out.println("过期时间: " + claims.getExpiration());
//    }
}