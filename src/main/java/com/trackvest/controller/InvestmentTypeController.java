package com.trackvest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.trackvest.dto.InvestmentTypeDTO;
import com.trackvest.service.InvestmentTypeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/investment-types")
public class InvestmentTypeController {

    @Autowired
    private InvestmentTypeService investmentTypeService;

    @PostMapping
    public ResponseEntity<InvestmentTypeDTO> createType(@Valid @RequestBody InvestmentTypeDTO dto) {
        return ResponseEntity.ok(investmentTypeService.createInvestmentType(dto));
    }

    @GetMapping
    public ResponseEntity<List<InvestmentTypeDTO>> getAllTypes() {
        return ResponseEntity.ok(investmentTypeService.getAllInvestmentTypes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InvestmentTypeDTO> getTypeById(@PathVariable Integer id) {
        return ResponseEntity.ok(investmentTypeService.getInvestmentTypeById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InvestmentTypeDTO> updateType(@PathVariable Integer id, @Valid @RequestBody InvestmentTypeDTO dto) {
        return ResponseEntity.ok(investmentTypeService.updateInvestmentType(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteType(@PathVariable Integer id) {
        investmentTypeService.deleteInvestmentType(id);
        return ResponseEntity.ok("Investment type deleted successfully");
    }
}
