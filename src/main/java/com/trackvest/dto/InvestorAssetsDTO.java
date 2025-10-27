package com.trackvest.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class InvestorAssetsDTO {
	public InvestorAssetsDTO(Integer assetId, @NotNull(message = "Investor is required") InvestorDTO investor,
			@NotNull(message = "Investment is required") InvestmentOptionDTO investment,
			@NotNull(message = "Quantity is required") @DecimalMin(value = "0.0", inclusive = false, message = "Quantity must be positive") BigDecimal quantity,
			@NotNull(message = "Buy price is required") @DecimalMin(value = "0.0", inclusive = false, message = "Buy price must be positive") BigDecimal buyPrice,
			LocalDateTime lastUpdated) {
		super();
		this.assetId = assetId;
		this.investor = investor;
		this.investment = investment;
		this.quantity = quantity;
		this.buyPrice = buyPrice;
		this.lastUpdated = lastUpdated;
	}

	public InvestorAssetsDTO() {
		super();
	}

	private Integer assetId;

    @NotNull(message = "Investor is required")
    private InvestorDTO investor;

    @NotNull(message = "Investment is required")
    private InvestmentOptionDTO investment;

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    private BigDecimal quantity;

    public Integer getAssetId() {
		return assetId;
	}

	public void setAssetId(Integer assetId) {
		this.assetId = assetId;
	}

	public InvestorDTO getInvestor() {
		return investor;
	}

	public void setInvestor(InvestorDTO investor) {
		this.investor = investor;
	}

	public InvestmentOptionDTO getInvestment() {
		return investment;
	}

	public void setInvestment(InvestmentOptionDTO investment) {
		this.investment = investment;
	}

	public BigDecimal getQuantity() {
		return quantity;
	}

	public void setQuantity(BigDecimal quantity) {
		this.quantity = quantity;
	}

	public BigDecimal getBuyPrice() {
		return buyPrice;
	}

	public void setBuyPrice(BigDecimal buyPrice) {
		this.buyPrice = buyPrice;
	}

	public LocalDateTime getLastUpdated() {
		return lastUpdated;
	}

	public void setLastUpdated(LocalDateTime lastUpdated) {
		this.lastUpdated = lastUpdated;
	}

	@NotNull(message = "Buy price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Buy price must be positive")
    private BigDecimal buyPrice;

    private LocalDateTime lastUpdated;
}
