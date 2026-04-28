package com.alpharecon.user.service.handler;

import com.alpharecon.user.service.dto.UserRequest;
import com.alpharecon.user.service.dto.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse create(UserRequest req);
    List<UserResponse> getAll();
    UserResponse getById(Long id);
    UserResponse update(Long id, UserRequest req);
    void delete(Long id);
}