package com.trackvest.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.trackvest.dao.entity.InvestmentOptionEntity;

@Repository
public interface InvestmentOptionDao extends JpaRepository<InvestmentOptionEntity,Integer>{
    List<InvestmentOptionEntity> findByTypeTypeId(Integer typeId);
    List<InvestmentOptionEntity> findByNameContainingIgnoreCase(String name);
}
