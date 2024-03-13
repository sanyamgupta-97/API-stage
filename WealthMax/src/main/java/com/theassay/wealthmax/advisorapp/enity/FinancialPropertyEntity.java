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
@Table(name = "financial_property")
public class FinancialPropertyEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "advisor_id")
	private String advisorId;
	
	@Column(name = "financial_id")
	private Long financialId;
	
	@Column(name = "property_name")
	private String propertyName;

	@Column(name = "property_type")
	private String propertyType;
	
	@Column(name = "postcode")
	private String postcode;
	
	@Column(name = "value")
	private String value;
	
	@Column(name = "mortgage")
	private String mortgage;
	
}
