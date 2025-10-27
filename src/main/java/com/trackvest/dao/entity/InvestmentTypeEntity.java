package com.trackvest.dao.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "investment_types")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class InvestmentTypeEntity {

    public Integer getTypeId() {
		return typeId;
	}

	public void setTypeId(Integer typeId) {
		this.typeId = typeId;
	}

	public InvestmentTypeEntity(Integer typeId, String typeName, List<InvestmentOptionEntity> investmentOptions) {
		super();
		this.typeId = typeId;
		this.typeName = typeName;
		this.investmentOptions = investmentOptions;
	}

	public InvestmentTypeEntity() {
		super();
	}

	public String getTypeName() {
		return typeName;
	}

	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}

	public List<InvestmentOptionEntity> getInvestmentOptions() {
		return investmentOptions;
	}

	public void setInvestmentOptions(List<InvestmentOptionEntity> investmentOptions) {
		this.investmentOptions = investmentOptions;
	}

	@Id
    @Column(name = "type_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer typeId;

    @Column(name="type_name")
    private String typeName;
    
    @OneToMany(mappedBy="type", cascade=CascadeType.ALL)
    private List<InvestmentOptionEntity> investmentOptions;
}