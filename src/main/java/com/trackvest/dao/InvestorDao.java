package com.trackvest.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.trackvest.dao.entity.InvestorEntity;

@Repository
public interface InvestorDao extends JpaRepository<InvestorEntity,Integer>{
	Optional<InvestorEntity> findByUserUserId(Integer userId);
}
