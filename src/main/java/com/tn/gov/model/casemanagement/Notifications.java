package com.tn.gov.model.casemanagement;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;

public class Notifications implements Serializable {

    private static final long serialVersionUID = 6504984227923838538L;

    private String statefilenbr;
    private String cnfrmnbr;
    private Date cnfrmdte;
	private String ccnfrmnbr;
    private Date ccnfrmdte;
    private String clmntfirstname;
	private String emprname;
	private String rgststa;
	private String evntdesc;
	private Date evntdte;


     public static long getSerialversionuid() {
		return serialVersionUID;
	}
    public String getStatefilenbr() {
		return statefilenbr;
	}
    public void setStatefilenbr(String statefilenbr) {
		this.statefilenbr = statefilenbr;
	}
     public String getCnfrmnbr() {
		return cnfrmnbr;
	}
    public void setCnfrmnbr(String cnfrmnbr) {
		this.cnfrmnbr = cnfrmnbr;
	}
    
    public Date getCnfrmdte() {
		return cnfrmdte;
	}
    public void setCnfrmdte(Date cnfrmdte) {
		this.cnfrmdte = cnfrmdte;
	}

	public String getCCnfrmnbr() {
		return ccnfrmnbr;
	}
    public void setCCnfrmnbr(String ccnfrmnbr) {
		this.ccnfrmnbr = ccnfrmnbr;
	}
    
    public Date getCCnfrmdte() {
		return ccnfrmdte;
	}
    public void setCCnfrmdte(Date ccnfrmdte) {
		this.ccnfrmdte = ccnfrmdte;
	}
     public String getClmntfirstname() {
		return clmntfirstname;
	}
    public void setClmntfirstname(String clmntfirstname) {
		this.clmntfirstname = clmntfirstname;
	}
	 public String getemprname() {
		return emprname;
	}
    public void setEmprname(String emprname) {
		this.emprname = emprname;
	}
    public String getRgststa() {
		return rgststa;
	}
    public void setRgststa(String rgststa) {
		this.rgststa = rgststa;
	}

	  public String getEvntdesc() {
		return evntdesc;
	}
    public void setEvntdesc(String evntdesc) {
		this.evntdesc = evntdesc;
	}
	  public Date getEvntdte() {
		return evntdte;
	}
    public void setEvntdte(Date evntdte) {
		this.evntdte = evntdte;
	}

     @Override
	public String toString() {
		return "NotificationsEntity [statefilenbr=" + statefilenbr + ", cnfrmnbr=" + cnfrmnbr				
				+ ", cnfrmdte=" + cnfrmdte + ", cnfrmnbr=" + cnfrmnbr + ", cnfrmdte=" + cnfrmdte				
				+ ", clmntfirstname=" + clmntfirstname + ", emprname=" +emprname + " , rgststa=" + rgststa + ", evntdesc="	+ evntdesc
				+ ", evntdte=" + evntdte	
				+ "]";
	}
}


    

    
    