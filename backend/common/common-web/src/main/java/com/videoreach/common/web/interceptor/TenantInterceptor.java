package com.videoreach.common.web.interceptor;

import com.videoreach.common.core.util.JwtUtil;
import com.videoreach.common.web.context.TenantContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Map;

/**
 * 租户上下文解析拦截器
 * 优先从 Authorization: Bearer <token> 解析 JWT 载荷，
 * 兼顾 HTTP 请求头 X-Tenant-Id, X-User-Id, X-Username 读取多租户与操作人信息
 */
@Component
public class TenantInterceptor implements HandlerInterceptor {

    public static final String HEADER_AUTH = "Authorization";
    public static final String HEADER_TENANT_ID = "X-Tenant-Id";
    public static final String HEADER_USER_ID = "X-User-Id";
    public static final String HEADER_USERNAME = "X-Username";
    public static final String HEADER_ROLE = "X-Role";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String tokenTenantId = null;
        String tokenUserId = null;
        String tokenUsername = null;
        String tokenRole = null;

        // 1. 尝试从 Authorization: Bearer <token> 中解析 JWT
        String authHeader = request.getHeader(HEADER_AUTH);
        if (StringUtils.hasText(authHeader) && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7).trim();
            Map<String, Object> claims = JwtUtil.parseClaims(token);
            if (claims != null) {
                tokenTenantId = (String) claims.get("tenantId");
                tokenUserId = (String) claims.get("userId");
                tokenUsername = (String) claims.get("username");
                tokenRole = (String) claims.get("role");
            }
        }

        // 2. 租户 ID 优先级：JWT Claims (已登录有效凭证) > X-Tenant-Id 请求头 > Query Param > DEFAULT_TENANT_ID
        String tenantId = tokenTenantId;
        if (!StringUtils.hasText(tenantId)) {
            tenantId = request.getHeader(HEADER_TENANT_ID);
        }
        if (!StringUtils.hasText(tenantId)) {
            tenantId = request.getParameter("tenantId");
        }
        if (StringUtils.hasText(tenantId)) {
            TenantContext.setTenantId(tenantId.trim());
        } else {
            TenantContext.setTenantId(TenantContext.DEFAULT_TENANT_ID);
        }

        // 3. 用户 ID 优先级：JWT Claims > X-User-Id 请求头
        String userId = tokenUserId;
        if (!StringUtils.hasText(userId)) {
            userId = request.getHeader(HEADER_USER_ID);
        }
        if (StringUtils.hasText(userId)) {
            TenantContext.setUserId(userId.trim());
        }

        // 4. 用户名优先级：JWT Claims > X-Username 请求头
        String username = tokenUsername;
        if (!StringUtils.hasText(username)) {
            username = request.getHeader(HEADER_USERNAME);
        }
        if (StringUtils.hasText(username)) {
            TenantContext.setUsername(username.trim());
        }

        // 5. 角色优先级：JWT Claims > X-Role 请求头
        String role = tokenRole;
        if (!StringUtils.hasText(role)) {
            role = request.getHeader(HEADER_ROLE);
        }
        if (StringUtils.hasText(role)) {
            TenantContext.setRole(role.trim());
        }

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        TenantContext.clear();
    }
}
