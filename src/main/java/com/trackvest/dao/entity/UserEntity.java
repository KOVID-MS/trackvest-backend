package com.trackvest.dao.entity;


import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "users",uniqueConstraints = {@UniqueConstraint(columnNames = {"username"}) })
@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserEntity {

    @Id
    @Column(name="user_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer userId;

    public UserEntity(Integer userId, String username, String password, List<UserRoleEntity> userRoles, InvestorEntity investor) {
		super();
		this.userId = userId;
		this.username = username;
		this.password = password;
		this.userRoles = userRoles;
		this.investor = investor;
	}

	public Integer getUserId() {
		return userId;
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

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public UserEntity() {
		super();
	}

	public List<UserRoleEntity> getUserRoles() {
		return userRoles;
	}

	public void setUserRoles(List<UserRoleEntity> userRoles) {
		this.userRoles = userRoles;
	}

	@Column(name="username")
    private String username;

    @Column(name="password")
    private String password;
   
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private InvestorEntity investor;
    
    @OneToMany(mappedBy="user",fetch= FetchType.LAZY)
    private List<UserRoleEntity> userRoles = new ArrayList<UserRoleEntity>();

	public InvestorEntity getInvestor() {
		return investor;
	}

	public void setInvestor(InvestorEntity investor) {
		this.investor = investor;
	};
    
}
