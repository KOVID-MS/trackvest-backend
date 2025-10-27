package com.trackvest.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.trackvest.dao.RoleDao;
import com.trackvest.dao.UserDao;
import com.trackvest.dao.UserRoleDao;
import com.trackvest.dao.entity.UserRoleEntity;
import com.trackvest.dto.UserRoleDTO;

@Service
public class UserRoleService {

    @Autowired
    private UserRoleDao userRoleRepository;

    @Autowired
    private UserDao userRepository;

    @Autowired
    private RoleDao roleRepository;

    // ===== Assign Role =====
    public UserRoleDTO assignRole(UserRoleDTO dto) {
        UserRoleEntity entity = new UserRoleEntity();
        entity.setUser(userRepository.findById(dto.getUser().getUserId())
                .orElseThrow(() -> new RuntimeException("User not found")));
        entity.setRole(roleRepository.findById(dto.getRole().getRoleId())
                .orElseThrow(() -> new RuntimeException("Role not found")));
        userRoleRepository.save(entity);
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    // ===== Get All UserRoles =====
    public List<UserRoleDTO> getAllUserRoles() {
        return userRoleRepository.findAll().stream().map(entity -> {
            UserRoleDTO dto = new UserRoleDTO();
            BeanUtils.copyProperties(entity, dto);
            return dto;
        }).collect(Collectors.toList());
    }

    // ===== Get UserRole by ID =====
    public UserRoleDTO getUserRoleById(Integer id) {
        UserRoleEntity entity = userRoleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("UserRole not found"));
        UserRoleDTO dto = new UserRoleDTO();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    // ===== Get Roles by User ID =====
    public List<UserRoleDTO> getRolesByUser(Integer userId) {
        return userRoleRepository.findByUserUserId(userId).stream().map(entity -> {
            UserRoleDTO dto = new UserRoleDTO();
            BeanUtils.copyProperties(entity, dto);
            return dto;
        }).collect(Collectors.toList());
    }

    // ===== Remove UserRole =====
    public void deleteUserRole(Integer id) {
        userRoleRepository.deleteById(id);
    }
}
