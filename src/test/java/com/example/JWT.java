package com.example;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JWT {

        @Test
        public void testGenJwt() {
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", 10);
            claims.put("username", "itheima");

            String jwt = Jwts.builder()//使用构造器创建JWT
                    .signWith(SignatureAlgorithm.HS256, "aXRjYXN0")//设置签名算法和密钥（Header，Signature）
                    .addClaims(claims)//设置自定义数据（Payload）
                    .setExpiration(new Date(System.currentTimeMillis() + 12 * 3600 * 1000))//设置过期时间（Payload）
                    .compact();//创建JWT并返回

            System.out.println(jwt);

        }

    @Test
        public void testParseJwt() {
           Claims claims = Jwts.parser().setSigningKey("aXRjYXN0")
                .parseClaimsJws("eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MTAsInVzZXJuYW1lIjoiaXRoZWltYSIsImV4cCI6MTc3NjI4ODUwM30.Xya0O6Nswt0woDId4gh9Yub-BJEmnkENy1lhS1Vkz18")
                .getBody();
           System.out.println(claims);
        }
}
