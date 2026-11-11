package com.videoreach.common.core.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

/**
 * 极简零外部依赖的标准 JWT (HS256) 编解码工具
 * 完全规避 JDK 25 下第三方 JWT 库潜在版本兼容性问题
 */
public final class JwtUtil {

    private static final ObjectMapper MAPPER = new ObjectMapper();
    private static final String DEFAULT_SECRET = "VideoReach-AI-Secret-Auth-Key-2026-SuperSecureTokenKey-MultiTenant";
    private static final String HEADER_JSON = "{\"alg\":\"HS256\",\"typ\":\"JWT\"}";
    private static final String ENCODED_HEADER = Base64.getUrlEncoder().withoutPadding().encodeToString(HEADER_JSON.getBytes(StandardCharsets.UTF_8));
    public static final long DEFAULT_EXPIRE_MILLIS = 7L * 24 * 60 * 60 * 1000; // 7 天有效期

    private JwtUtil() {}

    /**
     * 生成标准 HS256 JWT Token
     */
    public static String generateToken(String userId, String username, String phone, String tenantId, String role) {
        return generateToken(userId, username, phone, tenantId, role, DEFAULT_EXPIRE_MILLIS);
    }

    public static String generateToken(String userId, String username, String phone, String tenantId, String role, long ttlMillis) {
        try {
            long now = System.currentTimeMillis();
            long exp = now + ttlMillis;

            Map<String, Object> claims = new HashMap<>();
            claims.put("sub", userId);
            claims.put("userId", userId);
            claims.put("username", username);
            claims.put("phone", phone);
            claims.put("tenantId", tenantId);
            claims.put("role", role);
            claims.put("iat", now);
            claims.put("exp", exp);

            String payloadJson = MAPPER.writeValueAsString(claims);
            String encodedPayload = Base64.getUrlEncoder().withoutPadding().encodeToString(payloadJson.getBytes(StandardCharsets.UTF_8));

            String dataToSign = ENCODED_HEADER + "." + encodedPayload;
            String signature = sign(dataToSign, DEFAULT_SECRET);

            return dataToSign + "." + signature;
        } catch (Exception e) {
            throw new RuntimeException("生成 JWT 令牌失败", e);
        }
    }

    /**
     * 解析并校验 JWT Token，若签名非法或已过期则返回 null
     */
    public static Map<String, Object> parseClaims(String token) {
        if (token == null || token.trim().isEmpty()) {
            return null;
        }
        try {
            String[] parts = token.trim().split("\\.");
            if (parts.length != 3) {
                return null;
            }

            String dataToSign = parts[0] + "." + parts[1];
            String expectedSignature = sign(dataToSign, DEFAULT_SECRET);
            if (!MessageDigest.isEqual(expectedSignature.getBytes(StandardCharsets.UTF_8), parts[2].getBytes(StandardCharsets.UTF_8))) {
                return null; // 签名不匹配
            }

            byte[] payloadBytes = Base64.getUrlDecoder().decode(parts[1]);
            Map<String, Object> claims = MAPPER.readValue(payloadBytes, new TypeReference<Map<String, Object>>() {});

            Number expObj = (Number) claims.get("exp");
            if (expObj != null && System.currentTimeMillis() > expObj.longValue()) {
                return null; // 令牌已过期
            }

            return claims;
        } catch (Exception e) {
            return null;
        }
    }

    private static String sign(String data, String secret) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA256");
        SecretKeySpec secretKey = new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
        mac.init(secretKey);
        byte[] hmacBytes = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
        return Base64.getUrlEncoder().withoutPadding().encodeToString(hmacBytes);
    }
}
