package com.tms.app.dto;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

@Builder
@Data
@Accessors(chain=true)
public class UserDto {
    private String responseCode;
    private String responseMessage;
}
