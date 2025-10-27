package com.trackvest.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.trackvest.dao.entity.RoleEntity;

@Repository
public interface RoleDao extends JpaRepository<RoleEntity,Integer>{
	RoleEntity findByRoleName(String roleName);
}
