package com.trackvest.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDTO {

    private Integer userId;
    private String username;
    public Integer getUserId() {
		return userId;
	}
	public UserResponseDTO() {
		super();
	}
	public UserResponseDTO(Integer userId, String username, List<UserRoleDTO> roles,InvestorDTO investor, String token) {
		super();
		this.userId = userId;
		this.username = username;
		this.roles = roles;
		this.investor = investor;
		this.token = token;
	}
	public void setUserId(Integer userId) {
		this.userId = userId;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public List<UserRoleDTO> getRoles() {
		return roles;
	}
	public void setRoles(List<UserRoleDTO> roles) {
		this.roles = roles;
	}
	public String getToken() {
		return token;
	}
	public InvestorDTO getInvestor() {
		return investor;
	}
	public void setInvestor(InvestorDTO investor) {
		this.investor = investor;
	}
	public void setToken(String token) {
		this.token = token;
	}
	private List<UserRoleDTO> roles;
	private InvestorDTO investor;
    private String token;
}

