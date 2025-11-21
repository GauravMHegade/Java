package com.demo.beans;

import java.util.Date;

public class Vehicle {
	private int vId;
	private String ownername;
	private String vType;
	private Date dateOfPurchase;
	
	public Vehicle() {
		super();
	}

	public Vehicle(int vId, String ownername, String vType, Date date) {
		super();
		this.vId = vId;
		this.ownername = ownername;
		this.vType = vType;
		this.dateOfPurchase = date;
	}

	public int getvId() {
		return vId;
	}

	public void setvId(int vId) {
		this.vId = vId;
	}

	public String getOwnername() {
		return ownername;
	}

	public void setOwnername(String ownername) {
		this.ownername = ownername;
	}

	public String getvType() {
		return vType;
	}

	public void setvType(String vType) {
		this.vType = vType;
	}

	public Date getDateOfPurchase() {
		return dateOfPurchase;
	}

	public void setDateOfPurchase(Date dateOfPurchase) {
		this.dateOfPurchase = dateOfPurchase;
	}

	@Override
	public String toString() {
		return "Vehicle [vId=" + vId + ", ownername=" + ownername + ", vType=" + vType + ", dateOfPurchase="+dateOfPurchase + "]";
	}
	
	
	
}
