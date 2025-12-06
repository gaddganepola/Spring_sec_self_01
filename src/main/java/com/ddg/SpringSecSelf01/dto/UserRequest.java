package com.ddg.SpringSecSelf01.dto;

import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class UserRequest {

    private String username;
    private String password;
    private String role;

}
