package com.alpharecon.user.service.controller;

import com.alpharecon.user.service.dto.UserRequest;
import com.alpharecon.user.service.dto.UserResponse;
import com.alpharecon.user.service.handler.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @PostMapping
    public ResponseEntity<UserResponse> create(@Valid @RequestBody UserRequest req) {
        return ResponseEntity.ok(service.create(req));
    }

    @GetMapping
    public List<UserResponse> getAll() {

        return service.getAll();
    }

    @GetMapping("/{id}")
    public UserResponse getById(@PathVariable Long id) {

        return service.getById(id);
    }

    @PutMapping("/{id}")
    public UserResponse update(@PathVariable Long id, @RequestBody UserRequest req) {

        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {

        service.delete(id);
    }
}

/*public class UserController {

    private final UserRepository repository;

    public UserController(UserRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<UserRecord> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public UserRecord create(@RequestBody UserRecord user) {
        return repository.save(user);
    }

    @PutMapping("/{id}")
    public UserRecord update(@PathVariable Long id, @RequestBody UserRecord user) {
        user.setId(id);
        return repository.save(user);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }*/