package com.ddg.SpringSecSelf01.service;

import com.ddg.SpringSecSelf01.dto.UserRequest;
import com.ddg.SpringSecSelf01.dto.UserResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

public interface UserService {

    ResponseEntity<UserResponse> registerNewUser(UserRequest userRequest);
}
