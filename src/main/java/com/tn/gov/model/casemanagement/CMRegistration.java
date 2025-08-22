package com.tn.gov.model.casemanagement;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;

public class CMRegistration implements Serializable {

    private static final long serialVersionUID = 6504984227923838538L;
    private String cmindvrgstid;
	private String licnbr;
    private String ssn;
    private String lictyp;
	private String rgstnbr;
    private String pro;
    private String rgststa;
	private String cmprvrconme;
	private String indvfirstname;
	private String ttl;
	private String jobttl;
    private String action;
    private Date expDate;
    private String indvmidinit;
    private String indvlastnme;
    private String cmptst;
    private Date dteformrcv;
    private String cmnt;
    private String sigind;
    private String str1;
    private String str2;
    private String cty;
    private String st;
    private String zip1;
    private String zip2;
    private String phnenbr;
    private String faxnbr;
    private String email;
	private String prvrslfctrct;

public String getCmindvrgstid() {
		return cmindvrgstid;
	}
    public void setCmindvrgstid(String cmindvrgstid) {
		this.cmindvrgstid = cmindvrgstid;
	}
	
    public static long getSerialversionuid() {
		return serialVersionUID;
	}

    public Date getExpDate() {
		return expDate;
	}
    public void setExpDate(Date expDate) {
		this.expDate = expDate;
	}

     public String getLicnbr() {
		return licnbr;
	}
    public void setLicnbr(String licnbr) {
		this.licnbr = licnbr;
	}
     public String getSsn() {
		return ssn;
	}
    public void setSsn(String ssn) {
		this.ssn = ssn;
	}
      public String getLictyp() {
		return lictyp;
	}
    public void setLictyp(String lictyp) {
		this.lictyp = lictyp;
	}

    public String getRgstnbr() {
		return  rgstnbr;
	}
    public void setRgstnbr(String  rgstnbr) {
		this.rgstnbr =  rgstnbr;
	}
     public String getPro() {
		return pro;
	}
    public void setPro(String pro) {
		this.pro = pro;
	}
     public String getRgststa() {
		return rgststa;
	}
    public void setRgststa(String rgststa) {
		this.rgststa = rgststa;
	}

     public String getCmprvrconme() {
		return cmprvrconme;
	}
    public void setCmprvrconme(String cmprvrconme) {
		this.cmprvrconme = cmprvrconme;
	}

     public String getIndvfirstname() {
		return indvfirstname;
	}
    public void setIndvfirstname(String indvfirstname) {
		this.indvfirstname = indvfirstname;
	}
    public String getTtl() {
		return ttl;
	}
    public void setTtl(String ttl) {
		this.ttl = ttl;
	}
	public String getJobttl() {
		return jobttl;
	}
    public void setJobttl(String jobttl) {
		this.jobttl = jobttl;
	}
    public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;

	}
     public String getIndvmidinit () {
		return indvmidinit ;
	}
	public void setIndvmidinit (String indvmidinit ) {
		this.indvmidinit  = indvmidinit ;

	}
     public String getIndvlastnme () {
		return indvlastnme ;
	}
	public void setIndvlastnme (String indvlastnme ) {
		this.indvlastnme  = indvlastnme ;

	}

     public String getCmptst () {
		return cmptst ;
	}
	public void setCmptst (String cmptst) {
		this.cmptst  = cmptst ;

	}

     public Date getDteformrcv () {
		return dteformrcv;
	}
	public void setDteformrcv (Date dteformrcv) {
		this.dteformrcv = dteformrcv ;

	}
      public String getCmnt() {
		return cmnt;
	}
	public void setCmnt (String cmnt) {
		this.cmnt = cmnt ;

	}
   
     public String getSigind() {
		return sigind;
	}
	public void setSigind(String sigind) {
		this.sigind = sigind ;

	}
     public String getStr1() {
		return str1;
	}
	public void setStr1(String str1) {
		this.str1 = str1;

	}
     public String getStr2() {
		return str2;
	}
	public void setStr2(String str2) {
		this.str2 = str2;
    }
     public String getCty() {
		return cty;
	}
	public void setCty(String cty) {
		this.cty = cty;
    }
      public String getSt() {
		return st;
	}
	public void setSt(String st) {
		this.st = st;
    }
     public String getZip1() {
		return zip1;
	}
	public void setZip1(String zip1) {
		this.zip1 = zip1;
    }
     public String getZip2() {
		return zip2;
	}
	public void setZip2(String zip2) {
		this.zip1 = zip2;
    }
     public String getPhnenbr() {
		return phnenbr;
	}
	public void setPhnenbr(String phnenbr) {
		this.phnenbr = phnenbr;
    }
      public String getFaxnbr() {
		return faxnbr;
	}
	public void setFaxnbr(String faxnbr) {
		this.faxnbr= faxnbr;
    }
      public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email= email;
    }

	 public String getPrvrslfctrct() {
		return prvrslfctrct;
	}
	public void setPrvrslfctrct(String prvrslfctrct) {
		this.prvrslfctrct=prvrslfctrct;
    }

     @Override
	public String toString() {
		return "CMRegistrationEntity [licnbr=" + licnbr + ", ssn=" + ssn				
				+ ", lictyp=" + lictyp + ", rgstnbr=" + rgstnbr + ", pro=" + pro				
				+ ", rgststa=" + rgststa + ", cmprvrconme=" + cmprvrconme + " , indvfirstname=" + indvfirstname + ", ttl="	+ ttl
				+ ",  action=" + action + "indvmidinit=" + indvmidinit + ", indvlastnme=" + indvlastnme + ", cmptst=" + cmptst 
                + ", dteformrcv=" + dteformrcv + "cmnt=" + cmnt + ", sigind=" + sigind + ", str1=" + str1 + ", str2=" + str2
                + ", cty=" + cty + ", st=" + st + ", zip1=" + zip1 + ",zip2=" + zip2 + ", phnenbr=" + phnenbr + ",faxnbr=" + faxnbr
                +", email=" + email + ", prvrslfctrct=" + prvrslfctrct
				+ "]";
	}
	public Object getCmprvrrgstid() {
		// TODO Auto-generated method stub
		return null;
	}
	public void setCmprvrrgstid(String string) {
		// TODO Auto-generated method stub
		
	}
}