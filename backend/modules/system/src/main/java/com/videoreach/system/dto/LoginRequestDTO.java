package com.videoreach.system.dto;

import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;

public class LoginRequestDTO implements Serializable {

    private String loginType; // "sms" 或 "password"，默认 "sms"

    @NotBlank(message = "手机号码不能为空")
    private String phone;

    private String code; // 短信验证码

    private String password; // 登录密码

    public LoginRequestDTO() {}

    public String getLoginType() {
        return loginType != null ? loginType : "sms";
    }

    public void setLoginType(String loginType) {
        this.loginType = loginType;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
