package com.example.util;

public class JwtContext {
    
    private static final ThreadLocal<String> JWT_LOCAL = new ThreadLocal<>();

    public static void setJwt(String jwt) {
        JWT_LOCAL.set(jwt);
    }

    public static String getJwt() {
        return JWT_LOCAL.get();
    }

    public static void remove() {
        JWT_LOCAL.remove();
    }
}
