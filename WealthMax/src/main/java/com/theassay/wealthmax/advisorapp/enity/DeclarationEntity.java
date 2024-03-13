package com.theassay.wealthmax.advisorapp.enity;

import java.sql.Date;

import javax.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "declaration")
public class DeclarationEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "advisor_id")
	private String advisorId;
	
	@Column(name = "post") 
	private String post;
	
	@Column(name = "phone")
	private String phone;
	
	@Column(name = "sms")
	private String sms;
	
	@Column(name = "email")
	private String email;

	@Lob
	@Column(name = "signature", columnDefinition = "TEXT")
	private String signature;
	
	@Column(name = "print_name")
	private String printName;
	
	@Column(name = "position")
	private String position;
	
	@Column(name = "date")
	private Date date;
	
	@Column(name = "additional_notes")
	private String additionalNotes;

	@Column(name = "signer_name")
	private String signerName;

	@Column(name="ip_address")
	private String ipAddress;
	
}
