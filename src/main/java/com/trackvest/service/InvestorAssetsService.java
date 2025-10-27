package com.trackvest.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.trackvest.dao.InvestorAssetsDao;
import com.trackvest.dao.entity.InvestorAssetsEntity;
import com.trackvest.dto.InvestmentOptionDTO;
import com.trackvest.dto.InvestorAssetsDTO;
import com.trackvest.dto.InvestorDTO;

@Service
public class InvestorAssetsService {

    @Autowired
    private InvestorAssetsDao investorAssetsRepository;

    public InvestorAssetsDTO createAsset(InvestorAssetsDTO dto) {
        InvestorAssetsEntity entity = new InvestorAssetsEntity();
        BeanUtils.copyProperties(dto, entity);
        investorAssetsRepository.save(entity);
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    public List<InvestorAssetsDTO> getAllAssets() {
        return investorAssetsRepository.findAll().stream().map(entity -> {
            InvestorAssetsDTO dto = new InvestorAssetsDTO();
            BeanUtils.copyProperties(entity, dto);
            return dto;
        }).toList();
    }

    public List<InvestorAssetsDTO> getAssetsByInvestor(Integer investorId) {
        return investorAssetsRepository.findByInvestorInvestorId(investorId).stream().map(entity -> {
            InvestorAssetsDTO dto = new InvestorAssetsDTO();
            BeanUtils.copyProperties(entity, dto);
            return dto;
        }).toList();
    }

    public void deleteAsset(Integer id) {
        investorAssetsRepository.deleteById(id);
    }
    
    public InvestorAssetsDTO getAssetById(Integer assetId) {
        InvestorAssetsEntity entity = investorAssetsRepository.findById(assetId)
                .orElseThrow(() -> new RuntimeException("Asset not found"));

        InvestorAssetsDTO dto = new InvestorAssetsDTO();
        BeanUtils.copyProperties(entity, dto);
        dto.setInvestor(new InvestorDTO());
        BeanUtils.copyProperties(entity.getInvestor(), dto.getInvestor());
        dto.setInvestment(new InvestmentOptionDTO());
        BeanUtils.copyProperties(entity.getInvestment(), dto.getInvestment());

        return dto;
    }

    // ===== Update Asset =====
    public InvestorAssetsDTO updateAsset(Integer assetId, InvestorAssetsDTO dto) {
        InvestorAssetsEntity entity = investorAssetsRepository.findById(assetId)
                .orElseThrow(() -> new RuntimeException("Asset not found"));

        if (dto.getQuantity() != null) {
            entity.setQuantity(dto.getQuantity());  // now BigDecimal
        }
        if (dto.getBuyPrice() != null) {
            entity.setBuyPrice(dto.getBuyPrice());
        }

        entity.setLastUpdated(LocalDateTime.now());
        investorAssetsRepository.save(entity);

        BeanUtils.copyProperties(entity, dto);
        dto.setInvestor(new InvestorDTO());
        BeanUtils.copyProperties(entity.getInvestor(), dto.getInvestor());
        dto.setInvestment(new InvestmentOptionDTO());
        BeanUtils.copyProperties(entity.getInvestment(), dto.getInvestment());

        return dto;
    }



}

