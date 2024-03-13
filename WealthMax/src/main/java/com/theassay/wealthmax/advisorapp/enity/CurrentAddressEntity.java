package com.theassay.wealthmax.advisorapp.enity;

import java.sql.Date;
import java.sql.Timestamp;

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
@Table(name = "current_address")
public class CurrentAddressEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "advisor_id")
	public String advisorId;
	
	@Column(name = "curr_address")
	public String currAddress;
	
	@Column(name = "post_code")
	public String postCode;
	
	@Column(name = "residential_status")
	public String residentialStatus;
	
	@Column(name = "stay_start_date")
	public Date stayStartDate;
	
	@Column(name = "created_on")
	public Timestamp createdOn;
	
	@Column(name = "created_by")
	public String createdBy;
	
	@Column(name="last_updated_on")
	public Timestamp lastUpdatedOn;
	
	@Column(name = "last_updated_by")
	public String lastUpdatedBy;

	
	@Column(name = "compliance_comments" , columnDefinition = "TEXT")
	public String complianceComments;

	@Column(name = "manual_enter")
	public String manualEnter;
}
