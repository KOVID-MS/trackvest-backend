package com.trackvest.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RoleDTO {
    private Integer roleId;
    
    @NotBlank(message = "Role name is required")
    private String roleName;
    
    public Integer getRoleId() {
		return roleId;
	}

	public RoleDTO(Integer roleId, @NotBlank(message = "Role name is required") String roleName,
			List<UserRoleDTO> userRoles) {
		super();
		this.roleId = roleId;
		this.roleName = roleName;
		this.userRoles = userRoles;
	}

	public RoleDTO() {
		super();
	}

	public void setRoleId(Integer roleId) {
		this.roleId = roleId;
	}

	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}

	public List<UserRoleDTO> getUserRoles() {
		return userRoles;
	}

	public void setUserRoles(List<UserRoleDTO> userRoles) {
		this.userRoles = userRoles;
	}

	private List<UserRoleDTO> userRoles;
}
