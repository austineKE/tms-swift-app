package com.tms.app.dto;

import lombok.Data;

@Data
public class TokenRes {
    private String token;
    private String user;
    private String expiresIn;
}
