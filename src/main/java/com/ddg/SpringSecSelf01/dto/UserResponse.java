package com.ddg.SpringSecSelf01.dto;

import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class UserResponse {

    private Long id;
    private String username;
    private String role;

}
