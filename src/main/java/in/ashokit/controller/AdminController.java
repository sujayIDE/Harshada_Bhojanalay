package in.ashokit.controller;

import in.ashokit.dto.AdminRequestDTO;
import in.ashokit.dto.AdminResponseDTO;
import in.ashokit.dto.LoginRequestDTO;
import in.ashokit.dto.LoginResponseDTO;

import in.ashokit.service.AdminService;
import in.ashokit.service.AdminAuthService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private AdminAuthService adminAuthService;

    // Register Admin
    @PostMapping("/register")
    public ResponseEntity<AdminResponseDTO> createAdmin(
            @Valid @RequestBody AdminRequestDTO requestDTO) {

        AdminResponseDTO response =
                adminService.createAdmin(requestDTO);

        return new ResponseEntity<>(
                response,
                HttpStatus.CREATED
        );
    }

    // Admin Login
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @Valid @RequestBody LoginRequestDTO requestDTO) {

        LoginResponseDTO response =
                adminAuthService.login(requestDTO);

        return ResponseEntity.ok(response);
    }
}