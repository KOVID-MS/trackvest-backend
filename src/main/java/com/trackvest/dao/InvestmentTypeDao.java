package com.trackvest.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.trackvest.dao.entity.InvestmentTypeEntity;

@Repository
public interface InvestmentTypeDao extends JpaRepository<InvestmentTypeEntity,Integer>{
	InvestmentTypeEntity findByTypeName(String typeName);
}
