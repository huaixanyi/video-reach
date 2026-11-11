package com.videoreach.system.service;

import com.videoreach.system.dto.LoginRequestDTO;
import com.videoreach.system.dto.SendCodeRequestDTO;
import com.videoreach.system.dto.TrialRegisterDTO;
import com.videoreach.system.vo.AuthResponseVO;

import java.util.Map;

/**
 * 认证与多租户用户管理服务
 */
public interface AuthService {

    Map<String, Object> sendSmsCode(SendCodeRequestDTO dto);

    AuthResponseVO login(LoginRequestDTO dto);

    AuthResponseVO registerTrial(TrialRegisterDTO dto);

    AuthResponseVO getCurrentUserProfile();

    void logout();
}
