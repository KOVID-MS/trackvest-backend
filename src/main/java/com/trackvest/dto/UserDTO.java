package com.trackvest.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserDTO {

    public Integer getUserId() {
		return userId;
	}

	public UserDTO() {
		super();
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public UserDTO(Integer userId,
			@NotBlank(message = "Username is required") @Size(min = 3, max = 50, message = "Username must be 3-50 characters") String username,
			@NotBlank(message = "Password is required") @Size(min = 4, max = 100, message = "Password must be 4-100 characters") String password,
			List<UserRoleDTO> userRoles) {
		super();
		this.userId = userId;
		this.username = username;
		this.password = password;
		this.userRoles = userRoles;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public List<UserRoleDTO> getUserRoles() {
		return userRoles;
	}

	public void setUserRoles(List<UserRoleDTO> userRoles) {
		this.userRoles = userRoles;
	}

	private Integer userId;

    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 50, message = "Username must be 3-50 characters")
    private String username;

    @NotBlank(message = "Password is required")
    @Size(min = 4, max = 100, message = "Password must be 6-100 characters")
    private String password;

    private List<UserRoleDTO> userRoles;
}