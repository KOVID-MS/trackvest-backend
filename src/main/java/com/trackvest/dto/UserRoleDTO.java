package com.trackvest.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserRoleDTO {
    private Integer userRoleId;

    @NotNull(message = "User cannot be null")
    private UserDTO user;

    @NotNull(message = "Role cannot be null")
    private RoleDTO role;

	public UserRoleDTO(Integer userRoleId, @NotNull(message = "User cannot be null") UserDTO user,
			@NotNull(message = "Role cannot be null") RoleDTO role) {
		super();
		this.userRoleId = userRoleId;
		this.user = user;
		this.role = role;
	}

	public UserRoleDTO() {
		super();
	}

	public Integer getUserRoleId() {
		return userRoleId;
	}

	public void setUserRoleId(Integer userRoleId) {
		this.userRoleId = userRoleId;
	}

	public UserDTO getUser() {
		return user;
	}

	public void setUser(UserDTO user) {
		this.user = user;
	}

	public RoleDTO getRole() {
		return role;
	}

	public void setRole(RoleDTO role) {
		this.role = role;
	}
}