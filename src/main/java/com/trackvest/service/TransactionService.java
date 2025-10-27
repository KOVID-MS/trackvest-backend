package com.trackvest.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.trackvest.dao.InvestmentOptionDao;
import com.trackvest.dao.InvestorAssetsDao;
import com.trackvest.dao.InvestorDao;
import com.trackvest.dao.TransactionDao;
import com.trackvest.dao.entity.InvestmentOptionEntity;
import com.trackvest.dao.entity.InvestorAssetsEntity;
import com.trackvest.dao.entity.InvestorEntity;
import com.trackvest.dao.entity.TransactionEntity;
import com.trackvest.dto.InvestmentOptionDTO;
import com.trackvest.dto.InvestorDTO;
import com.trackvest.dto.TransactionDTO;

@Service
public class TransactionService {

    @Autowired
    private TransactionDao transactionRepository;

    @Autowired
    private InvestorDao investorRepository;

    @Autowired
    private InvestmentOptionDao investmentOptionRepository;

    @Autowired
    private InvestorAssetsDao investorAssetsRepository;

    public TransactionDTO createTransaction(TransactionDTO dto) {
        InvestorEntity investor = investorRepository.findById(dto.getInvestor().getInvestorId())
                .orElseThrow(() -> new RuntimeException("Investor not found"));

        InvestmentOptionEntity investment = dto.getInvestment() != null
                ? investmentOptionRepository.findById(dto.getInvestment().getInvestmentId())
                        .orElseThrow(() -> new RuntimeException("Investment not found"))
                : null;

        TransactionEntity entity = new TransactionEntity();
        BeanUtils.copyProperties(dto, entity);
        entity.setInvestor(investor);
        entity.setInvestment(investment);
        entity.setCreatedAt(LocalDateTime.now());


        switch (dto.getTransactionType()) {
            case "BUY" -> handleBuy(investor, investment, dto);
            case "SELL" -> handleSell(investor, investment, dto);
            case "RECHARGE" -> handleRecharge(investor,dto.getAmount());
        }

        transactionRepository.save(entity);
        investorRepository.save(investor);
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    private void handleBuy(InvestorEntity investor, InvestmentOptionEntity investment, TransactionDTO dto) {
        BigDecimal totalCost = dto.getUnitPrice().multiply(dto.getQuantity());

        if (investor.getWalletBalance().compareTo(totalCost) < 0) {
            throw new RuntimeException("Insufficient funds");
        }
        investor.setWalletBalance(investor.getWalletBalance().subtract(totalCost));
        investment.setAvailableUnits(investment.getAvailableUnits().subtract(dto.getQuantity()));
        InvestorAssetsEntity asset = investorAssetsRepository
                .findByInvestorAndInvestment(investor, investment)
                .orElse(new InvestorAssetsEntity(null, investor, investment, BigDecimal.ZERO, dto.getUnitPrice(), LocalDateTime.now()));

        asset.setQuantity(asset.getQuantity().add(dto.getQuantity()));
        asset.setBuyPrice(dto.getUnitPrice());
        asset.setLastUpdated(LocalDateTime.now());

        investorAssetsRepository.save(asset);
        investmentOptionRepository.save(investment);
    }

    private void handleSell(InvestorEntity investor, InvestmentOptionEntity investment, TransactionDTO dto) {
        InvestorAssetsEntity asset = investorAssetsRepository
                .findByInvestorAndInvestment(investor, investment)
                .orElseThrow(() -> new RuntimeException("No holdings found"));

        if (asset.getQuantity().compareTo(dto.getQuantity()) < 0) {
            throw new RuntimeException("Not enough units to sell");
        }

        asset.setQuantity(asset.getQuantity().subtract(dto.getQuantity()));
        BigDecimal totalAmount = dto.getUnitPrice().multiply(dto.getQuantity());
        investor.setWalletBalance(investor.getWalletBalance().add(totalAmount));
        investment.setAvailableUnits(investment.getAvailableUnits().add(dto.getQuantity()));

        asset.setLastUpdated(LocalDateTime.now());
        investorAssetsRepository.save(asset);
        investmentOptionRepository.save(investment);
    }

    private void handleRecharge(InvestorEntity investor, BigDecimal amount) {
        investor.setWalletBalance(investor.getWalletBalance().add(amount));
    }

    public List<TransactionDTO> getAllTransactions() {
        return transactionRepository.findAll().stream().map(entity -> {
            TransactionDTO dto = new TransactionDTO();
            BeanUtils.copyProperties(entity, dto);
            return dto;
        }).toList();
    }
    
    public TransactionDTO getTransactionById(Integer transactionId) {
        TransactionEntity entity = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        TransactionDTO response = new TransactionDTO();
        BeanUtils.copyProperties(entity, response);

        if (entity.getInvestor() != null) {
            response.setInvestor(new InvestorDTO());
            BeanUtils.copyProperties(entity.getInvestor(), response.getInvestor());
        }

        if (entity.getInvestment() != null) {
            response.setInvestment(new InvestmentOptionDTO());
            BeanUtils.copyProperties(entity.getInvestment(), response.getInvestment());
        }

        return response;
    }

    // ===== Get All Transactions for a Specific Investor =====
    public List<TransactionDTO> getTransactionsByInvestor(Integer investorId) {
        List<TransactionEntity> transactions = transactionRepository.findByInvestorInvestorId(investorId);

        return transactions.stream().map(entity -> {
        	TransactionDTO dto = new TransactionDTO();
            BeanUtils.copyProperties(entity, dto);

            dto.setInvestor(new InvestorDTO());
            BeanUtils.copyProperties(entity.getInvestor(), dto.getInvestor());

            if (entity.getInvestment() != null) {
                dto.setInvestment(new InvestmentOptionDTO());
                BeanUtils.copyProperties(entity.getInvestment(), dto.getInvestment());
            }

            return dto;
        }).collect(Collectors.toList());
    }

    // ===== Delete Transaction =====
    public void deleteTransaction(Integer transactionId) {
        TransactionEntity entity = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
        transactionRepository.delete(entity);
    }

}

