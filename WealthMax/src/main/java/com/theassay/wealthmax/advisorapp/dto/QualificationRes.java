package com.theassay.wealthmax.advisorapp.dto;

import java.util.Date;

import lombok.Data;

@Data
public class QualificationRes {

	   public String status;
	   public Long id;
	   public String advisorId;
	   public String cemap;
	   public Date cemapDateAttained;
	   public String maq;
	   public Date maqDateAttained;
	   public String cemapBridge;
	   public Date cemapBridgeDateAttained;
	   public String fpcCefa;
	   public Date fpcCefaDateAttained;
	   public String cflCf6;
	   public Date cflCf6DateAttained;
	   public String otherRow1Col1;
	   public String otherRow1Col2;
	   public String otherRow1Col3;
	   public String otherRow2Col1;
	   public String otherRow2Col2;
	   public String otherRow2Col3;
	   public String otherRow3Col1;
	   public String otherRow3Col2;
	   public String otherRow3Col3;
	   public String eduQual;
	   public Date eduQualDateAttained;
	   public String complianceComments;
}
