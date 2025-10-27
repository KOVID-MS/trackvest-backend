package com.trackvest.service;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.trackvest.dao.RoleDao;
import com.trackvest.dao.entity.RoleEntity;
import com.trackvest.dto.RoleDTO;

@Service
public class RoleService {

    @Autowired
    private RoleDao roleRepository;

    public RoleDTO createRole(RoleDTO dto) {
        RoleEntity entity = new RoleEntity();
        BeanUtils.copyProperties(dto, entity);
        roleRepository.save(entity);
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    public List<RoleDTO> getAllRoles() {
        return roleRepository.findAll().stream().map(entity -> {
            RoleDTO dto = new RoleDTO();
            BeanUtils.copyProperties(entity, dto);
            return dto;
        }).toList();
    }

    public RoleDTO getRoleById(Integer id) {
        RoleEntity entity = roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Role not found"));
        RoleDTO dto = new RoleDTO();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    public RoleDTO updateRole(Integer id, RoleDTO dto) {
        RoleEntity entity = roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Role not found"));
        BeanUtils.copyProperties(dto, entity);
        roleRepository.save(entity);
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    public void deleteRole(Integer id) {
        roleRepository.deleteById(id);
    }
}

