package com.trackvest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.trackvest.dto.UserRoleDTO;
import com.trackvest.service.UserRoleService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/user-roles")
public class UserRoleController {

    @Autowired
    private UserRoleService userRoleService;


    // ===== Get All UserRoles =====
    @GetMapping
    public ResponseEntity<List<UserRoleDTO>> getAllUserRoles() {
        List<UserRoleDTO> roles = userRoleService.getAllUserRoles();
        return ResponseEntity.ok(roles);
    }

    // ===== Get UserRole by ID =====
    @GetMapping("/{id}")
    public ResponseEntity<UserRoleDTO> getUserRoleById(@PathVariable Integer id) {
        UserRoleDTO response = userRoleService.getUserRoleById(id);
        return ResponseEntity.ok(response);
    }

    // ===== Get Roles for a Specific User =====
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserRoleDTO>> getRolesByUser(@PathVariable Integer userId) {
        List<UserRoleDTO> roles = userRoleService.getRolesByUser(userId);
        return ResponseEntity.ok(roles);
    }

    // ===== Delete a UserRole =====
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUserRole(@PathVariable Integer id) {
        userRoleService.deleteUserRole(id);
        return ResponseEntity.ok("UserRole deleted successfully");
    }
}

