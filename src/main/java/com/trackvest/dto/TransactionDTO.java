package com.trackvest.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TransactionDTO {

	public Integer getTransactionId() {
		return transactionId;
	}

	public TransactionDTO(Integer transactionId, @NotNull(message = "Investor is required") InvestorDTO investor,
			InvestmentOptionDTO investment, @NotBlank(message = "Transaction type is required") String transactionType,
			@DecimalMin(value = "0.0", inclusive = false, message = "Quantity must be positive") BigDecimal quantity,
			@DecimalMin(value = "0.0", inclusive = false, message = "Unit price must be positive") BigDecimal unitPrice,
			@DecimalMin(value = "0.0", inclusive = false, message = "Amount must be positive") BigDecimal amount,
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

	public TransactionDTO() {
		super();
	}

	public void setTransactionId(Integer transactionId) {
		this.transactionId = transactionId;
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

	public String getTransactionType() {
		return transactionType;
	}

	public void setTransactionType(String transactionType) {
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

	private Integer transactionId;

	@NotNull(message = "Investor is required")
	private InvestorDTO investor;

	private InvestmentOptionDTO investment; // can be null for RECHARGE

	@NotBlank(message = "Transaction type is required")
	private String transactionType; // BUY, SELL, RECHARGE

	@DecimalMin(value = "0.0", inclusive = false, message = "Quantity must be positive")
	private BigDecimal quantity;

	@DecimalMin(value = "0.0", inclusive = false, message = "Unit price must be positive")
	private BigDecimal unitPrice;

	@DecimalMin(value = "0.0", inclusive = false, message = "Amount must be positive")
	private BigDecimal amount;

	private LocalDateTime createdAt;
}
