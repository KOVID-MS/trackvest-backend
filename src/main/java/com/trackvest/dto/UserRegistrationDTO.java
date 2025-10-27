package com.trackvest.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class UserRegistrationDTO {
	
	@NotNull(message = "Investor details are required")
    @Valid
	private UserDTO user;
	
	public UserRegistrationDTO() {
		super();
	}

	public UserDTO getUser() {
		return user;
	}

	public UserRegistrationDTO(@NotNull(message = "Investor details are required") @Valid UserDTO user,
			@NotNull(message = "Investor details are required") @Valid InvestorDTO investor) {
		super();
		this.user = user;
		this.investor = investor;
	}

	public void setUser(UserDTO user) {
		this.user = user;
	}

	public InvestorDTO getInvestor() {
		return investor;
	}

	public void setInvestor(InvestorDTO investor) {
		this.investor = investor;
	}

	@NotNull(message = "Investor details are required")
    @Valid
	private InvestorDTO investor;

}
