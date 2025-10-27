package com.trackvest.service;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.trackvest.dao.InvestmentTypeDao;
import com.trackvest.dao.entity.InvestmentTypeEntity;
import com.trackvest.dto.InvestmentTypeDTO;

@Service
public class InvestmentTypeService {

    @Autowired
    private InvestmentTypeDao investmentTypeRepository;

    public InvestmentTypeDTO createInvestmentType(InvestmentTypeDTO dto) {
        InvestmentTypeEntity entity = new InvestmentTypeEntity();
        BeanUtils.copyProperties(dto, entity);
        investmentTypeRepository.save(entity);
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    public List<InvestmentTypeDTO> getAllInvestmentTypes() {
        return investmentTypeRepository.findAll().stream().map(entity -> {
            InvestmentTypeDTO dto = new InvestmentTypeDTO();
            BeanUtils.copyProperties(entity, dto);
            return dto;
        }).toList();
    }

    public InvestmentTypeDTO getInvestmentTypeById(Integer id) {
        InvestmentTypeEntity entity = investmentTypeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Investment type not found"));
        InvestmentTypeDTO dto = new InvestmentTypeDTO();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    public InvestmentTypeDTO updateInvestmentType(Integer id, InvestmentTypeDTO dto) {
        InvestmentTypeEntity entity = investmentTypeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Investment type not found"));
        BeanUtils.copyProperties(dto, entity);
        investmentTypeRepository.save(entity);
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    public void deleteInvestmentType(Integer id) {
        investmentTypeRepository.deleteById(id);
    }
}

