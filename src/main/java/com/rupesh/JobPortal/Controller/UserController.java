package com.rupesh.JobPortal.Controller;

import com.rupesh.JobPortal.DTO.LoginRequestDTO;
import com.rupesh.JobPortal.DTO.LoginResponseDTO;
import com.rupesh.JobPortal.DTO.SignUpRequestDTO;
import com.rupesh.JobPortal.Entity.Role;
import com.rupesh.JobPortal.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO)
    {
        return ResponseEntity.ok(userService.loginUser(loginRequestDTO));
    }

    @PostMapping("/signup")
    public ResponseEntity<SignUpRequestDTO> signup(@Valid @RequestBody SignUpRequestDTO signUpRequestDTO)
    {
        return ResponseEntity.ok(userService.signUpUser(signUpRequestDTO));
    }

    @PutMapping("/admin/users/{id}/role")
    public ResponseEntity<?> changeRole(@PathVariable Long id,
                                        @RequestParam Role role) {

        userService.changeUserRole(id, role);
        return ResponseEntity.ok("Role updated to " + role);
    }

}
