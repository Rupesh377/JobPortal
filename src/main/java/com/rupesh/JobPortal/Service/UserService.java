package com.rupesh.JobPortal.Service;

import com.rupesh.JobPortal.DTO.LoginRequestDTO;
import com.rupesh.JobPortal.DTO.LoginResponseDTO;
import com.rupesh.JobPortal.DTO.SignUpRequestDTO;
import com.rupesh.JobPortal.Entity.Role;
import com.rupesh.JobPortal.Entity.User;
import com.rupesh.JobPortal.Repository.UserRepository;
import com.rupesh.JobPortal.Security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public SignUpRequestDTO signUpUser(SignUpRequestDTO signUpRequestDTO) {
        User user = userRepository.findByEmail(signUpRequestDTO.getEmail()).orElse(null);

        if (user != null)
            throw new IllegalArgumentException("User exists");

        user = User.builder()
                .email(signUpRequestDTO.getEmail())
                .username(signUpRequestDTO.getUsername())
                .password(passwordEncoder.encode(signUpRequestDTO.getPassword()))
                .role(Role.JOB_SEEKER)
                .build();

        userRepository.save(user);
        return signUpRequestDTO;
    }

    public LoginResponseDTO loginUser(LoginRequestDTO loginRequestDTO) {

        User user = userRepository.findByEmail(loginRequestDTO.getEmail()).orElse(null);

        if (user != null && passwordEncoder.matches(loginRequestDTO.getPassword(), user.getPassword()))
        {

            String token = jwtUtil.generateAccessToken(user.getEmail() , user.getRole().name());
            return new LoginResponseDTO(token , user.getId());
        }
        throw new RuntimeException("Incorrect Password");
    }

    public void changeUserRole(Long userId, Role role) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setRole(role);
        userRepository.save(user);
    }

}