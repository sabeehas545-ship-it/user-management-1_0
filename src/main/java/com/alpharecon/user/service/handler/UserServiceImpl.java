package com.alpharecon.user.service.handler;

import com.alpharecon.user.service.dto.UserRequest;
import com.alpharecon.user.service.dto.UserResponse;
import com.alpharecon.user.service.entity.User;
import com.alpharecon.user.service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository repo;
    private final UserMapper mapper;

    @Override
    public UserResponse create(UserRequest req) {
        return mapper.toResponse(repo.save(mapper.toEntity(req)));
    }

    @Override
    public List<UserResponse> getAll() {
        return repo.findAll().stream().map(mapper::toResponse).toList();
    }

    @Override
    public UserResponse getById(Long id) {
        User u = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return mapper.toResponse(u);
    }

    @Override
    public UserResponse update(Long id, UserRequest req) {
        User u = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        u.setName(req.getName());
        u.setEmail(req.getEmail());
        u.setNote(req.getNote());

        return mapper.toResponse(repo.save(u));
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Component
    public static class UserMapper {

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
}
