package com.trackvest.dto;


import java.math.BigDecimal;
import java.util.List;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class InvestorDTO {

    private Integer investorId;

    public InvestorDTO(Integer investorId, @NotBlank(message = "Name is required") String name,
			@Email(message = "Invalid email format") @NotBlank(message = "Email is required") String email,
			@NotBlank(message = "Gender is required") String gender,
			@NotNull(message = "Contact number is required") Long contactNumber,
			@PositiveOrZero(message = "Wallet balance cannot be negative") BigDecimal walletBalance,
			@NotNull(message = "User is required") UserDTO user, List<TransactionDTO> transactions,
			List<InvestorAssetsDTO> assets) {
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
	public InvestorDTO() {
		super();
	}
	public Integer getInvestorId() {
		return investorId;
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
	public BigDecimal getWalletBalance() {
		return walletBalance;
	}
	public void setWalletBalance(BigDecimal walletBalance) {
		this.walletBalance = walletBalance;
	}
	public UserDTO getUser() {
		return user;
	}
	public void setUser(UserDTO user) {
		this.user = user;
	}
	public List<TransactionDTO> getTransactions() {
		return transactions;
	}
	public void setTransactions(List<TransactionDTO> transactions) {
		this.transactions = transactions;
	}
	public List<InvestorAssetsDTO> getAssets() {
		return assets;
	}
	public void setAssets(List<InvestorAssetsDTO> assets) {
		this.assets = assets;
	}
	@NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Gender is required")
    private String gender;

    @NotNull(message = "Contact number is required")
    private Long contactNumber;

    @PositiveOrZero(message = "Wallet balance cannot be negative")
    private BigDecimal walletBalance;

    private UserDTO user;

    private List<TransactionDTO> transactions;
    private List<InvestorAssetsDTO> assets;
}
