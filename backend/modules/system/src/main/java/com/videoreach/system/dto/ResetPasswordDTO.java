package com.videoreach.system.dto;

import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;

public class ResetPasswordDTO implements Serializable {

    @NotBlank(message = "新密码不能为空")
    private String newPassword;

    public ResetPasswordDTO() {}

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }
}
