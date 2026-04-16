package com.tms.app.dto;

import lombok.Data;

import java.util.List;

@Data
public class AuthUser {
    private String username;
    private Integer userId;
    private List<String> roles;

    public AuthUser(String username, Integer userId,  List<String> roles) {
        this.username = username;
        this.userId = userId;
        this.roles = roles;
    }

}
