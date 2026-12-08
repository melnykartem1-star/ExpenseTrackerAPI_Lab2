package org.my.expensetrackerapi.service;

import lombok.RequiredArgsConstructor;
import org.my.expensetrackerapi.dto.user.UserRequest;
import org.my.expensetrackerapi.dto.user.UserResponse;
import org.my.expensetrackerapi.exception.NotFoundException;
import org.my.expensetrackerapi.mapper.UserMapper;
import org.my.expensetrackerapi.repository.InMemoryUserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final InMemoryUserRepository userRepository;
    private final UserMapper userMapper;

    public UserResponse createUser(UserRequest request) {
        var user = userMapper.toEntity(request);
        return userMapper.toResponse(userRepository.save(user));
    }

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(userMapper::toResponse)
                .toList();
    }

    public UserResponse getUserById(Long id) {
        return userRepository.findById(id)
                .map(userMapper::toResponse)
                .orElseThrow(() -> new NotFoundException("User not found with id: " + id));
    }

    public void deleteUser(Long id) {
        if (!userRepository.deleteById(id)) {
            throw new NotFoundException("User not found with id: " + id);
        }
    }
}
