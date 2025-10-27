package com.trackvest.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.trackvest.dao.entity.UserRoleEntity;

@Repository
public interface UserRoleDao extends JpaRepository<UserRoleEntity,Integer> {
    List<UserRoleEntity> findByUserUserId(Integer userId);
    List<UserRoleEntity> findByRoleRoleId(Integer roleId);
}
