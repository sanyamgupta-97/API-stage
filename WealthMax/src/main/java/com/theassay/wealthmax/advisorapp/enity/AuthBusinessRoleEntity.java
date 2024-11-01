package com.theassay.wealthmax.advisorapp.enity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "auth_business_role")
public class AuthBusinessRoleEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "advisor_id")
	public String advisorId;
	
	@Column(name = "authorisation_id")
	public Long authorisationId;
	
	@Column(name = "role")
	public String role;
	
	@Column(name = "value")
	public String value;
	
}
