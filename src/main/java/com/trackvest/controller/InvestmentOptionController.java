package com.trackvest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.trackvest.dto.InvestmentOptionDTO;
import com.trackvest.service.InvestmentOptionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/investments")
public class InvestmentOptionController {

    @Autowired
    private InvestmentOptionService investmentOptionService;

    @PostMapping
    public ResponseEntity<InvestmentOptionDTO> createInvestment(@Valid @RequestBody InvestmentOptionDTO dto) {
        return ResponseEntity.ok(investmentOptionService.createInvestmentOption(dto));
    }

    @GetMapping
    public ResponseEntity<List<InvestmentOptionDTO>> getAllInvestments() {
        return ResponseEntity.ok(investmentOptionService.getAllInvestmentOptions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InvestmentOptionDTO> getInvestmentById(@PathVariable Integer id) {
        return ResponseEntity.ok(investmentOptionService.getInvestmentById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InvestmentOptionDTO> updateInvestment(@PathVariable Integer id, @Valid @RequestBody InvestmentOptionDTO dto) {
        return ResponseEntity.ok(investmentOptionService.updateInvestmentOption(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteInvestment(@PathVariable Integer id) {
        investmentOptionService.deleteInvestmentOption(id);
        return ResponseEntity.ok("Investment deleted successfully");
    }
}
