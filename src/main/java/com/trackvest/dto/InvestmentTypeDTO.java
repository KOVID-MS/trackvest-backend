package com.trackvest.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class InvestmentTypeDTO {

    public Integer getTypeId() {
		return typeId;
	}

	public InvestmentTypeDTO(Integer typeId, @NotBlank(message = "Type name is required") String typeName,
			List<InvestmentOptionDTO> investmentOptions) {
		super();
		this.typeId = typeId;
		this.typeName = typeName;
		this.investmentOptions = investmentOptions;
	}

	public void setTypeId(Integer typeId) {
		this.typeId = typeId;
	}

	public InvestmentTypeDTO() {
		super();
	}

	public String getTypeName() {
		return typeName;
	}

	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}

	public List<InvestmentOptionDTO> getInvestmentOptions() {
		return investmentOptions;
	}

	public void setInvestmentOptions(List<InvestmentOptionDTO> investmentOptions) {
		this.investmentOptions = investmentOptions;
	}

	private Integer typeId;

    @NotBlank(message = "Type name is required")
    private String typeName;

    private List<InvestmentOptionDTO> investmentOptions;
}
