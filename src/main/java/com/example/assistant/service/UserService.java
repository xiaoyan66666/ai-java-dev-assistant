package com.example.assistant.service;

import com.example.assistant.dto.UserCreateRequest;
import com.example.assistant.dto.UserUpdateRequest;
import com.example.assistant.exception.NotFoundException;
import com.example.assistant.model.User;
import com.example.assistant.repository.UserRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final AtomicLong idGenerator = new AtomicLong(0);
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> list() {
        return userRepository.findAll();
    }

    public User get(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("user not found: " + id));
    }

    public User create(UserCreateRequest request) {
        LocalDateTime now = LocalDateTime.now();
        User user = new User();
        user.setId(idGenerator.incrementAndGet());
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setCreatedAt(now);
        user.setUpdatedAt(now);
        return userRepository.save(user);
    }

    public User update(Long id, UserUpdateRequest request) {
        User user = get(id);
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setUpdatedAt(LocalDateTime.now());
        return userRepository.save(user);
    }

    public void delete(Long id) {
        get(id);
        userRepository.deleteById(id);
    }
}
