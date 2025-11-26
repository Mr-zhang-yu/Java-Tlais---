package com.zhang.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.Map;

/**
 * @author Mr.zhang
 * @date 2025/11/26 12:33
 */

/**
 * 注册生成JWT令牌
 */
public class JwtUtils {
    private static String signKey = "emhhbmc";
    private static Long expire = 43200000L;

    public static String generateJwt(Map<String, Object> claims) {
        //1.生成JWT令牌
        String jwt = Jwts.builder()
                //方法用于将传入的 claims 参数（包含用户信息的键值对集合）添加到 JWT 令牌的载荷部分。
                .addClaims(claims)
                //方法设置JWT令牌的签名算法和密钥
                .signWith(SignatureAlgorithm.HS256, signKey)
                //方法设置JWT令牌的过期时间
                .setExpiration(new Date(System.currentTimeMillis() + expire))
                //方法生成并返回一个包含上述设置的 JWT 令牌
                .compact();
        return jwt;
    }

    /**
     * 解析JWT令牌
     *
     * @param jwt JWT令牌
     * @return JWT第二部分负载 payload 中存储的内容
     */
    public static Claims parseToken(String jwt) {
        Claims claims = Jwts.parser()
                //指定用于验证JWT签名的密钥
                .setSigningKey(signKey)
                //解析并验证JWT令牌的有效性
                .parseClaimsJws(jwt)
                //从解析后的JWT令牌中提取并返回负载(payload)部分的内容
                .getBody();
        return claims;
    }
}
