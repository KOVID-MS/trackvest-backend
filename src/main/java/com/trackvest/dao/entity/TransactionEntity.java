package com.trackvest.dao.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="transaction_entity")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class TransactionEntity {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="transaction_id")
    private Integer transactionId;

    public TransactionEntity(Integer transactionId, InvestorEntity investor, InvestmentOptionEntity investment,
			TransactionType transactionType, BigDecimal quantity, BigDecimal unitPrice, BigDecimal amount,
			LocalDateTime createdAt) {
		super();
		this.transactionId = transactionId;
		this.investor = investor;
		this.investment = investment;
		this.transactionType = transactionType;
		this.quantity = quantity;
		this.unitPrice = unitPrice;
		this.amount = amount;
		this.createdAt = createdAt;
	}

	public TransactionEntity() {
		super();
	}

	public Integer getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(Integer transactionId) {
		this.transactionId = transactionId;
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

	public TransactionType getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(TransactionType transactionType) {
		this.transactionType = transactionType;
	}

	public BigDecimal getQuantity() {
		return quantity;
	}

	public void setQuantity(BigDecimal quantity) {
		this.quantity = quantity;
	}

	public BigDecimal getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(BigDecimal unitPrice) {
		this.unitPrice = unitPrice;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	@ManyToOne
    @JoinColumn(name = "investor_id", nullable = false)
    private InvestorEntity investor;

    @ManyToOne
    @JoinColumn(name = "investment_id")
    private InvestmentOptionEntity investment;

    @Enumerated(EnumType.STRING)
    @Column(name="transaction_type")
    private TransactionType transactionType;

    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal quantity;

    @Column(name="unit_price")
    private BigDecimal unitPrice;

    @Column(name="amount")
    private BigDecimal amount;

    @Column(name="created_at",updatable=false)
    private LocalDateTime createdAt;

    public enum TransactionType {
        BUY, SELL, RECHARGE
    }

}
