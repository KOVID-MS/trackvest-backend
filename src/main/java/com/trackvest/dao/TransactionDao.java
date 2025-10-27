package com.trackvest.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.trackvest.dao.entity.TransactionEntity;

@Repository
public interface TransactionDao extends JpaRepository<TransactionEntity,Integer>{
	List<TransactionEntity> findByInvestorInvestorId(Integer investorId);
}
