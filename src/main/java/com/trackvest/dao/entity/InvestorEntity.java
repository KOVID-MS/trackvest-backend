package com.trackvest.dao.entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="investors")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class InvestorEntity {
	public Integer getInvestorId() {
		return investorId;
	}

	public InvestorEntity() {
		super();
	}

	public InvestorEntity(Integer investorId, String name, String email, String gender, Long contactNumber,
			BigDecimal walletBalance, UserEntity user, List<TransactionEntity> transactions,
			List<InvestorAssetsEntity> assets) {
		super();
		this.investorId = investorId;
		this.name = name;
		this.email = email;
		this.gender = gender;
		this.contactNumber = contactNumber;
		this.walletBalance = walletBalance;
		this.user = user;
		this.transactions = transactions;
		this.assets = assets;
	}

	public void setInvestorId(Integer investorId) {
		this.investorId = investorId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public Long getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(Long contactNumber) {
		this.contactNumber = contactNumber;
	}



	public UserEntity getUser() {
		return user;
	}

	public void setUser(UserEntity user) {
		this.user = user;
	}

	public List<TransactionEntity> getTransactions() {
		return transactions;
	}

	public void setTransactions(List<TransactionEntity> transactions) {
		this.transactions = transactions;
	}

	public List<InvestorAssetsEntity> getAssets() {
		return assets;
	}

	public void setAssets(List<InvestorAssetsEntity> assets) {
		this.assets = assets;
	}

	@Id
    @Column(name="investor_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer investorId;
	
    @Column(name="name")
    private String name;

    @Column(name="email")
    private String email;

    @Column(name="gender")
    private String gender;
    
    @Column(name="contact_number")
    private Long contactNumber;

    @Column(name="wallet_balance")
    private BigDecimal walletBalance;

    @OneToOne
    @JoinColumn(name="user_id", nullable=false)
    private UserEntity user;
    
    public BigDecimal getWalletBalance() {
		return walletBalance;
	}

	public void setWalletBalance(BigDecimal walletBalance) {
		this.walletBalance = walletBalance;
	}

	@OneToMany(mappedBy = "investor",fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<TransactionEntity> transactions = new ArrayList<TransactionEntity>();

    @OneToMany(mappedBy = "investor",fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<InvestorAssetsEntity> assets = new ArrayList<InvestorAssetsEntity>();

}
