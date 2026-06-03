package com.ex05.service;

import com.ex05.dto.UserResponse;
import com.ex05.entity.User;
import com.ex05.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserResponse getCurrentUser(Authentication authentication) {
        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy user"));

        return new UserResponse(
                user.getId(),
                user.getPhone(),
                user.getEmail(),
                user.getRole()
        );
    }

    public UserResponse updateRole(Long id, String role) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy user id: " + id));

        if (!role.equals("ROLE_CUSTOMER")
                && !role.equals("ROLE_STAFF")
                && !role.equals("ROLE_ADMIN")) {
            throw new RuntimeException("Role không hợp lệ");
        }

        user.setRole(role);
        User savedUser = userRepository.save(user);

        return new UserResponse(
                savedUser.getId(),
                savedUser.getPhone(),
                savedUser.getEmail(),
                savedUser.getRole()
        );
    }
}