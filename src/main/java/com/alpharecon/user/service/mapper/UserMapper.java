package com.alpharecon.user.service.mapper;

import com.alpharecon.user.service.dto.UserRequest;
import com.alpharecon.user.service.dto.UserResponse;
import com.alpharecon.user.service.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(UserRequest req) {
        User u = new User();
        u.setName(req.getName());
        u.setEmail(req.getEmail());
        u.setNote(req.getNote());
        return u;
    }

    public UserResponse toResponse(User u) {
        UserResponse r = new UserResponse();
        r.setId(u.getId());
        r.setName(u.getName());
        r.setEmail(u.getEmail());
        r.setNote(u.getNote());
        return r;
    }
}