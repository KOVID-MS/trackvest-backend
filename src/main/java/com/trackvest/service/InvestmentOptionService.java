package com.trackvest.service;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.trackvest.dao.InvestmentOptionDao;
import com.trackvest.dao.InvestmentTypeDao;
import com.trackvest.dao.entity.InvestmentOptionEntity;
import com.trackvest.dto.InvestmentOptionDTO;
import com.trackvest.dto.InvestmentTypeDTO;

@Service
public class InvestmentOptionService {

    @Autowired
    private InvestmentOptionDao investmentOptionRepository;

    @Autowired
    private InvestmentTypeDao investmentTypeRepository;

    public InvestmentOptionDTO createInvestmentOption(InvestmentOptionDTO dto) {
        InvestmentOptionEntity entity = new InvestmentOptionEntity();
        BeanUtils.copyProperties(dto, entity);
        entity.setType(investmentTypeRepository.findById(dto.getType().getTypeId())
                .orElseThrow(() -> new RuntimeException("Type not found")));
        investmentOptionRepository.save(entity);
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    public List<InvestmentOptionDTO> getAllInvestmentOptions() {
        return investmentOptionRepository.findAll().stream().map(entity -> {
            InvestmentOptionDTO dto = new InvestmentOptionDTO();
            BeanUtils.copyProperties(entity, dto);
            return dto;
        }).toList();
    }

    public InvestmentOptionDTO updateInvestmentOption(Integer id, InvestmentOptionDTO dto) {
        InvestmentOptionEntity entity = investmentOptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Investment option not found"));
        BeanUtils.copyProperties(dto, entity);
        investmentOptionRepository.save(entity);
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    public void deleteInvestmentOption(Integer id) {
        investmentOptionRepository.deleteById(id);
    }

    public InvestmentOptionDTO getInvestmentById(Integer investmentId) {
        InvestmentOptionEntity entity = investmentOptionRepository.findById(investmentId)
                .orElseThrow(() -> new RuntimeException("Investment option not found"));

        InvestmentOptionDTO dto = new InvestmentOptionDTO();
        BeanUtils.copyProperties(entity, dto);

        if (entity.getType() != null) {
            InvestmentTypeDTO typeDTO = new InvestmentTypeDTO();
            BeanUtils.copyProperties(entity.getType(), typeDTO);
            dto.setType(typeDTO);
        }

        return dto;
    }
}

