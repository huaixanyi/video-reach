package com.videoreach.system.controller;

import com.videoreach.common.core.result.Result;
import com.videoreach.system.dto.LoginRequestDTO;
import com.videoreach.system.dto.SendCodeRequestDTO;
import com.videoreach.system.dto.TrialRegisterDTO;
import com.videoreach.system.service.AuthService;
import com.videoreach.system.vo.AuthResponseVO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * 统一认证与租户登录控制器
 */
@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * 发送短信验证码（测试开发环境内置 888888）
     */
    @PostMapping("/send-code")
    public Result<Map<String, Object>> sendSmsCode(@Valid @RequestBody SendCodeRequestDTO dto) {
        return Result.success(authService.sendSmsCode(dto));
    }

    /**
     * 用户统一登录接口（支持短信验证码与账号密码双模式）
     */
    @PostMapping("/login")
    public Result<AuthResponseVO> login(@Valid @RequestBody LoginRequestDTO dto) {
        return Result.success(authService.login(dto));
    }

    /**
     * 免费开通试用商户账号接口
     */
    @PostMapping("/register-trial")
    public Result<AuthResponseVO> registerTrial(@Valid @RequestBody TrialRegisterDTO dto) {
        return Result.success(authService.registerTrial(dto));
    }

    /**
     * 获取当前登录人会话信息、所属租户、门店档案及剩余算力点数
     */
    @GetMapping("/me")
    public Result<AuthResponseVO> getCurrentUser() {
        return Result.success(authService.getCurrentUserProfile());
    }

    /**
     * 退出登录
     */
    @PostMapping("/logout")
    public Result<String> logout() {
        authService.logout();
        return Result.success("退出登录成功");
    }
}
