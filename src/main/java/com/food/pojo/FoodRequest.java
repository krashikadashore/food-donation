package com.food.pojo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name="food_request")
public class FoodRequest 
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
  private int requestId;
  private int ngoId;
  private int donationId;
  private String requestStatus ;//(REQUESTED / APPROVED / REJECT)
  public FoodRequest() {
	super();
  }
  public FoodRequest(int ngoId, int donationId, String requestStatus) {
	super();
	
	this.ngoId = ngoId;
	this.donationId = donationId;
	this.requestStatus = requestStatus;
  }
  
  public int getNgoId() {
	return ngoId;
  }
  public void setNgoId(int ngoId) {
	this.ngoId = ngoId;
  }
  public int getDonationId() {
	return donationId;
  }
  public void setDonationId(int donationId) {
	this.donationId = donationId;
  }
  public String getRequestStatus() {
	return requestStatus;
  }
  public void setRequestStatus(String requestStatus) {
	this.requestStatus = requestStatus;
  }
  @Override
  public String toString() {
	return "FoodRequest [requestId=" + requestId + ", ngoId=" + ngoId + ", donationId=" + donationId
			+ ", requestStatus=" + requestStatus + "]";
  }
  
  

}
