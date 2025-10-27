package com.trackvest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.trackvest.dto.TransactionDTO;
import com.trackvest.service.TransactionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    // ===== Create Transaction (BUY / SELL / RECHARGE) =====
    @PostMapping
    public ResponseEntity<TransactionDTO> createTransaction(@Valid @RequestBody TransactionDTO dto) {
    	TransactionDTO response = transactionService.createTransaction(dto);
        return ResponseEntity.ok(response);
    }

    // ===== Get All Transactions =====
    @GetMapping
    public ResponseEntity<List<TransactionDTO>> getAllTransactions() {
        List<TransactionDTO> transactions = transactionService.getAllTransactions();
        return ResponseEntity.ok(transactions);
    }

    // ===== Get Transaction by ID =====
    @GetMapping("/{id}")
    public ResponseEntity<TransactionDTO> getTransactionById(@PathVariable Integer id) {
    	TransactionDTO response = transactionService.getTransactionById(id);
        return ResponseEntity.ok(response);
    }

    // ===== Get All Transactions for a Specific Investor =====
    @GetMapping("/investor/{investorId}")
    public ResponseEntity<List<TransactionDTO>> getTransactionsByInvestor(@PathVariable Integer investorId) {
        List<TransactionDTO> transactions = transactionService.getTransactionsByInvestor(investorId);
        return ResponseEntity.ok(transactions);
    }

    // ===== Delete Transaction =====
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTransaction(@PathVariable Integer id) {
        transactionService.deleteTransaction(id);
        return ResponseEntity.ok("Transaction deleted successfully");
    }
}
