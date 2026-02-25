package com.dansmultipro.TMS.dto.auth;


public class LoginResponseDto {
    private String fullname;
    private String rolecode;
    private String token;

    public LoginResponseDto(String fullname, String rolecode, String token) {
        this.fullname = fullname;
        this.rolecode = rolecode;
        this.token = token;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getRolecode() {
        return rolecode;
    }

    public void setRolecode(String rolecode) {
        this.rolecode = rolecode;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
