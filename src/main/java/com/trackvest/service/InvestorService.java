package com.trackvest.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.trackvest.dao.InvestorDao;
import com.trackvest.dao.UserDao;
import com.trackvest.dao.entity.InvestorEntity;
import com.trackvest.dao.entity.UserEntity;
import com.trackvest.dto.InvestorDTO;

@Service
public class InvestorService {

    @Autowired
    private InvestorDao investorRepository;

    @Autowired
    private UserDao userRepository;

    // === Create Investor linked to User ===
    public InvestorDTO createInvestor(InvestorDTO dto) {
        if (dto.getUser() == null || dto.getUser().getUserId() == null) {
            throw new RuntimeException("User reference is required to create an investor");
        }

        UserEntity user = userRepository.findById(dto.getUser().getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        InvestorEntity entity = new InvestorEntity();
        BeanUtils.copyProperties(dto, entity);
        entity.setUser(user);

        // Default wallet balance (0 if null)
        if (entity.getWalletBalance() == null) {
            entity.setWalletBalance(BigDecimal.ZERO);
        }

        investorRepository.save(entity);
        BeanUtils.copyProperties(entity, dto);

        return dto;
    }

    // === Fetch all investors ===
    public List<InvestorDTO> getAllInvestors() {
        return investorRepository.findAll().stream().map(entity -> {
            InvestorDTO dto = new InvestorDTO();
            BeanUtils.copyProperties(entity, dto);
            return dto;
        }).collect(Collectors.toList());
    }

    // === Get single investor by ID ===
    public InvestorDTO getInvestorById(Integer id) {
        InvestorEntity entity = investorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Investor not found"));
        InvestorDTO dto = new InvestorDTO();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    // === Update investor ===
    public InvestorDTO updateInvestor(Integer id, InvestorDTO dto) {
        InvestorEntity entity = investorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Investor not found"));

        BeanUtils.copyProperties(dto, entity, "investorId", "user");
        investorRepository.save(entity);

        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    // === Delete investor ===
    public void deleteInvestor(Integer id) {
        if (!investorRepository.existsById(id)) {
            throw new RuntimeException("Investor not found");
        }
        investorRepository.deleteById(id);
    }

    // === Recharge Wallet ===
    public InvestorDTO rechargeWallet(Integer investorId, Double amount) {
        InvestorEntity investor = investorRepository.findById(investorId)
                .orElseThrow(() -> new RuntimeException("Investor not found"));

        BigDecimal currentBalance = investor.getWalletBalance() != null
                ? investor.getWalletBalance()
                : BigDecimal.ZERO;

        investor.setWalletBalance(currentBalance.add(BigDecimal.valueOf(amount)));
        investorRepository.save(investor);

        InvestorDTO dto = new InvestorDTO();
        BeanUtils.copyProperties(investor, dto);
        return dto;
    }
}
