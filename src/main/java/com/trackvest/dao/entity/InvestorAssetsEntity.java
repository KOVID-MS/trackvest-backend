package com.trackvest.dao.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="investor_assets")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class InvestorAssetsEntity {
	@Id
	@Column(name="asset_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer assetId;

    public Integer getAssetId() {
		return assetId;
	}

	public void setAssetId(Integer assetId) {
		this.assetId = assetId;
	}

	public InvestorAssetsEntity(Integer assetId, InvestorEntity investor, InvestmentOptionEntity investment,
			BigDecimal quantity, BigDecimal buyPrice, LocalDateTime lastUpdated) {
		super();
		this.assetId = assetId;
		this.investor = investor;
		this.investment = investment;
		this.quantity = quantity;
		this.buyPrice = buyPrice;
		this.lastUpdated = lastUpdated;
	}

	public InvestorAssetsEntity() {
		super();
	}

	public InvestorEntity getInvestor() {
		return investor;
	}

	public void setInvestor(InvestorEntity investor) {
		this.investor = investor;
	}

	public InvestmentOptionEntity getInvestment() {
		return investment;
	}

	public void setInvestment(InvestmentOptionEntity investment) {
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

	@ManyToOne
    @JoinColumn(name = "investor_id", nullable = false)
    private InvestorEntity investor;

    @ManyToOne
    @JoinColumn(name = "investment_id", nullable = false)
    private InvestmentOptionEntity investment;

    @Column(name="quantity", precision = 18, scale = 8)
    private BigDecimal quantity = BigDecimal.ZERO;

    @Column(name="buy_price")
    private BigDecimal buyPrice = BigDecimal.ZERO;

    @Column(name="last_updated")
    private LocalDateTime lastUpdated = LocalDateTime.now();

}
