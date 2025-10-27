package com.trackvest.dao.entity;

import java.math.BigDecimal;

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
@Table(name = "investment_options")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class InvestmentOptionEntity {

    public InvestmentOptionEntity(Integer investmentId, InvestmentTypeEntity type, String name, BigDecimal unitPrice,
    		BigDecimal availableUnits) {
		super();
		this.investmentId = investmentId;
		this.type = type;
		this.name = name;
		this.unitPrice = unitPrice;
		this.availableUnits = availableUnits;
	}

	public InvestmentOptionEntity() {
		super();
	}

	public Integer getInvestmentId() {
		return investmentId;
	}

	public void setInvestmentId(Integer investmentId) {
		this.investmentId = investmentId;
	}

	public InvestmentTypeEntity getType() {
		return type;
	}

	public void setType(InvestmentTypeEntity type) {
		this.type = type;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public BigDecimal getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(BigDecimal unitPrice) {
		this.unitPrice = unitPrice;
	}

	public BigDecimal getAvailableUnits() {
		return availableUnits;
	}

	public void setAvailableUnits(BigDecimal availableUnits) {
		this.availableUnits = availableUnits;
	}

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer investmentId;

    @ManyToOne
    @JoinColumn(name = "type_id", nullable = false)
    private InvestmentTypeEntity type;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal unitPrice;

    @Column(nullable = false, precision = 18, scale = 8)
    private BigDecimal availableUnits; 

}

