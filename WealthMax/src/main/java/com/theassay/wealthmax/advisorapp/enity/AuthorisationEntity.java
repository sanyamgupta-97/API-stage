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
@Table(name = "authorisation")
public class AuthorisationEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "advisor_id")
	private String advisorId;
	
	@Column(name = "is_advisor")
	private String isAdvisor;

	@Column(name = "role")
	private String role;
	
	@Column(name = "overseas_business")
	private String overseasBusiness;
	
	@Column(name = "overseas_client")
	private String overseasClient;

	@Column(name = "compliance_comments" , columnDefinition = "TEXT")
	public String complianceComments;
	
}
