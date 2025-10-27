package com.trackvest.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class InvestmentOptionDTO {

    private Integer investmentId;

    public InvestmentOptionDTO(Integer investmentId, @NotBlank(message = "Investment name is required") String name,
			@NotNull(message = "Unit price is required") @DecimalMin(value = "0.01", message = "Unit price must be greater than 0") BigDecimal unitPrice,
			@NotNull(message = "Available units required") @Min(value = 0, message = "Available units cannot be negative") Integer availableUnits,
			@NotNull(message = "Investment type is required") InvestmentTypeDTO type) {
		super();
		this.investmentId = investmentId;
		this.name = name;
		this.unitPrice = unitPrice;
		this.availableUnits = availableUnits;
		this.type = type;
	}

	@NotBlank(message = "Investment name is required")
    private String name;

    public InvestmentOptionDTO() {
		super();
	}

	public Integer getInvestmentId() {
		return investmentId;
	}

	public void setInvestmentId(Integer investmentId) {
		this.investmentId = investmentId;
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

	public Integer getAvailableUnits() {
		return availableUnits;
	}

	public void setAvailableUnits(Integer availableUnits) {
		this.availableUnits = availableUnits;
	}

	public InvestmentTypeDTO getType() {
		return type;
	}

	public void setType(InvestmentTypeDTO type) {
		this.type = type;
	}

	@NotNull(message = "Unit price is required")
    @DecimalMin(value = "0.01", message = "Unit price must be greater than 0")
    private BigDecimal unitPrice;

    @NotNull(message = "Available units required")
    @Min(value = 0, message = "Available units cannot be negative")
    private Integer availableUnits;

    @NotNull(message = "Investment type is required")
    private InvestmentTypeDTO type;
}
