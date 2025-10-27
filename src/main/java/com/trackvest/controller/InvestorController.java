package com.trackvest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.trackvest.dto.InvestorDTO;
import com.trackvest.dto.TransactionDTO;
import com.trackvest.service.InvestorService;
import com.trackvest.service.TransactionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/investors")
public class InvestorController {

    @Autowired
    private InvestorService investorService;

    @Autowired
    private TransactionService transactionService;

    // ===== Create a new Investor =====
    @PostMapping
    public ResponseEntity<InvestorDTO> createInvestor(@Valid @RequestBody InvestorDTO dto) {
        InvestorDTO response = investorService.createInvestor(dto);
        return ResponseEntity.ok(response);
    }

    // ===== Get All Investors =====
    @GetMapping
    public ResponseEntity<List<InvestorDTO>> getAllInvestors() {
        List<InvestorDTO> investors = investorService.getAllInvestors();
        return ResponseEntity.ok(investors);
    }

    // ===== Get Investor by ID =====
    @GetMapping("/{id}")
    public ResponseEntity<InvestorDTO> getInvestorById(@PathVariable Integer id) {
        InvestorDTO response = investorService.getInvestorById(id);
        return ResponseEntity.ok(response);
    }

    // ===== Update Investor =====
    @PutMapping("/{id}")
    public ResponseEntity<InvestorDTO> updateInvestor(@PathVariable Integer id,
                                                      @Valid @RequestBody InvestorDTO dto) {
        InvestorDTO response = investorService.updateInvestor(id, dto);
        return ResponseEntity.ok(response);
    }

    // ===== Delete Investor =====
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteInvestor(@PathVariable Integer id) {
        investorService.deleteInvestor(id);
        return ResponseEntity.ok("Investor deleted successfully");
    }

    // ===== Recharge Wallet =====
    @PostMapping("/{id}/recharge")
    public ResponseEntity<InvestorDTO> rechargeWallet(@PathVariable Integer id,
                                                      @RequestParam Double amount) {
        InvestorDTO response = investorService.rechargeWallet(id, amount);
        return ResponseEntity.ok(response);
    }

    // ===== Get All Transactions for Investor =====
    @GetMapping("/{id}/transactions")
    public ResponseEntity<List<TransactionDTO>> getTransactions(@PathVariable Integer id) {
        List<TransactionDTO> transactions = transactionService.getTransactionsByInvestor(id);
        return ResponseEntity.ok(transactions);
    }
}
