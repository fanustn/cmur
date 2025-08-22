package com.tn.gov.model.casemanagement;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class CMRegIndv implements Serializable {

    private static final long serialVersionUID = 6502346838538L;
    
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
    private Long sigind;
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
	
	private Long rgtyp;
	private Long feePaid;
	private BigDecimal feeAmtPaid;
	private Date feeDtRcvd;
	private String feeCheckNme;
	private Long feeCheckNbr;
	private Date feeDtCheckSent;	
	
	public String getCmindvrgstid() {
		return cmindvrgstid;
	}
	public void setCmindvrgstid(String cmindvrgstid) {
		this.cmindvrgstid = cmindvrgstid;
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
		return rgstnbr;
	}
	public void setRgstnbr(String rgstnbr) {
		this.rgstnbr = rgstnbr;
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
	public Date getExpDate() {
		return expDate;
	}
	public void setExpDate(Date expDate) {
		this.expDate = expDate;
	}
	public String getIndvmidinit() {
		return indvmidinit;
	}
	public void setIndvmidinit(String indvmidinit) {
		this.indvmidinit = indvmidinit;
	}
	public String getIndvlastnme() {
		return indvlastnme;
	}
	public void setIndvlastnme(String indvlastnme) {
		this.indvlastnme = indvlastnme;
	}
	public String getCmptst() {
		return cmptst;
	}
	public void setCmptst(String cmptst) {
		this.cmptst = cmptst;
	}
	public Date getDteformrcv() {
		return dteformrcv;
	}
	public void setDteformrcv(Date dteformrcv) {
		this.dteformrcv = dteformrcv;
	}
	public String getCmnt() {
		return cmnt;
	}
	public void setCmnt(String cmnt) {
		this.cmnt = cmnt;
	}
	public Long getSigind() {
		return sigind;
	}
	public void setSigind(Long sigind) {
		this.sigind = sigind;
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
		this.zip2 = zip2;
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
		this.faxnbr = faxnbr;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPrvrslfctrct() {
		return prvrslfctrct;
	}
	public void setPrvrslfctrct(String prvrslfctrct) {
		this.prvrslfctrct = prvrslfctrct;
	}
	public Long getRgtyp() {
		return rgtyp;
	}
	public void setRgtyp(Long rgtyp) {
		this.rgtyp = rgtyp;
	}
	public Long getFeePaid() {
		return feePaid;
	}
	public void setFeePaid(Long feePaid) {
		this.feePaid = feePaid;
	}
	public BigDecimal getFeeAmtPaid() {
		return feeAmtPaid;
	}
	public void setFeeAmtPaid(BigDecimal feeAmtPaid) {
		this.feeAmtPaid = feeAmtPaid;
	}
	public Date getFeeDtRcvd() {
		return feeDtRcvd;
	}
	public void setFeeDtRcvd(Date feeDtRcvd) {
		this.feeDtRcvd = feeDtRcvd;
	}
	public String getFeeCheckNme() {
		return feeCheckNme;
	}
	public void setFeeCheckNme(String feeCheckNme) {
		this.feeCheckNme = feeCheckNme;
	}
	public Long getFeeCheckNbr() {
		return feeCheckNbr;
	}
	public void setFeeCheckNbr(Long feeCheckNbr) {
		this.feeCheckNbr = feeCheckNbr;
	}
	public Date getFeeDtCheckSent() {
		return feeDtCheckSent;
	}
	public void setFeeDtCheckSent(Date feeDtCheckSent) {
		this.feeDtCheckSent = feeDtCheckSent;
	}
	
}