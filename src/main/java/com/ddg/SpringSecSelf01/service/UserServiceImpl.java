package com.ddg.SpringSecSelf01.service;

import com.ddg.SpringSecSelf01.dto.UserRequest;
import com.ddg.SpringSecSelf01.dto.UserResponse;
import com.ddg.SpringSecSelf01.mapper.UserMapper;
import com.ddg.SpringSecSelf01.model.User;
import com.ddg.SpringSecSelf01.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    private final UserRepo userRepo;

    @Override
    public ResponseEntity<UserResponse> registerNewUser(UserRequest userRequest) {
        User user = userMapper.toUser(userRequest);
        User savedUser = userRepo.save(user);
        return new ResponseEntity<>(userMapper.toUserResponse(savedUser), HttpStatus.CREATED);
    }
}
