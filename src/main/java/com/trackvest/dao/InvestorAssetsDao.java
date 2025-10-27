package com.trackvest.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.trackvest.dao.entity.InvestmentOptionEntity;
import com.trackvest.dao.entity.InvestorAssetsEntity;
import com.trackvest.dao.entity.InvestorEntity;

@Repository
public interface InvestorAssetsDao extends JpaRepository<InvestorAssetsEntity,Integer>{
    Optional<InvestorAssetsEntity> findByInvestorAndInvestment(InvestorEntity investor, InvestmentOptionEntity investment);
    List<InvestorAssetsEntity> findByInvestorInvestorId(Integer investorId);
}
