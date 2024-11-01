package com.theassay.wealthmax.advisorapp.enity;

import java.sql.Date;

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
@Table(name = "directorships")
public class DirectorshipsEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "advisor_id")
	public String advisorId;
	
	@Column(name = "firm_name")
	public String firmName;
	
	@Column(name = "nature_of_business")
	public String natureOfBusiness;
	
	@Column(name = "role_in_business")
	public String roleInBusiness;
	
	@Column(name = "date_from")
	public Date dateFrom;
	
	@Column(name = "date_to")
	public Date dateTo;
	
	@Column(name = "shareholder")
	public String shareholder;
	
	@Column(name = "business_relationship")
	public String businessRelationship;

	@Column(name = "compliance_comments" , columnDefinition = "TEXT")
	public String complianceComments;
	
}
