package com.trackvest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.trackvest.dto.InvestorAssetsDTO;
import com.trackvest.service.InvestorAssetsService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/assets")
public class InvestorAssetsController {

    @Autowired
    private InvestorAssetsService assetsService;

    // ===== Create Asset =====
    @PostMapping
    public ResponseEntity<InvestorAssetsDTO> createAsset(@Valid @RequestBody InvestorAssetsDTO dto) {
        return ResponseEntity.ok(assetsService.createAsset(dto));
    }

    // ===== Get All Assets =====
    @GetMapping
    public ResponseEntity<List<InvestorAssetsDTO>> getAllAssets() {
        return ResponseEntity.ok(assetsService.getAllAssets());
    }


    @GetMapping("/{id}")
    public ResponseEntity<InvestorAssetsDTO> getAssetById(@PathVariable Integer id) {
        return ResponseEntity.ok(assetsService.getAssetById(id));
    }

    // ===== Update Asset =====
    @PutMapping("/{id}")
    public ResponseEntity<InvestorAssetsDTO> updateAsset(@PathVariable Integer id, @Valid @RequestBody InvestorAssetsDTO dto) {
        return ResponseEntity.ok(assetsService.updateAsset(id, dto));
    }

    // ===== Delete Asset =====
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAsset(@PathVariable Integer id) {
        assetsService.deleteAsset(id);
        return ResponseEntity.ok("Asset deleted successfully");
    }

    // ===== Get All Assets of an Investor =====
    @GetMapping("/investor/{investorId}")
    public ResponseEntity<List<InvestorAssetsDTO>> getAssetsByInvestor(@PathVariable Integer investorId) {
        return ResponseEntity.ok(assetsService.getAssetsByInvestor(investorId));
    }
}
