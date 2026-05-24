package com.food.pojo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="food_donation")
public class FoodDonation 
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int donationId;
    private String 	foodName;
    private int quantity;
    private String 	foodType ;  //(veg/non-veg)
    private String	expiryTime;
    private String 	location;
    private String status ;  //(PENDING / PICKED / DELIVERED)
    private int donorId; //fk
    
    
	public FoodDonation() {
		super();
	}


	public FoodDonation( String foodName, int quantity, String foodType, String expiryTime, String location,
			String status, int donorId) {
		super();
		
		this.foodName = foodName;
		this.quantity = quantity;
		this.foodType = foodType;
		this.expiryTime = expiryTime;
		this.location = location;
		this.status = status;
		this.donorId = donorId;
	}

	public String getFoodName() {
		return foodName;
	}


	public void setFoodName(String foodName) {
		this.foodName = foodName;
	}


	public int getQuantity() {
		return quantity;
	}


	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}


	public String getFoodType() {
		return foodType;
	}


	public void setFoodType(String foodType) {
		this.foodType = foodType;
	}


	public String getExpiryTime() {
		return expiryTime;
	}


	public void setExpiryTime(String expiryTime) {
		this.expiryTime = expiryTime;
	}


	public String getLocation() {
		return location;
	}


	public void setLocation(String location) {
		this.location = location;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	public int getDonorId() {
		return donorId;
	}


	public void setDonorId(int donorId) {
		this.donorId = donorId;
	}


	@Override
	public String toString() {
		return "FoodDonation [donationId=" + donationId + ", foodName=" + foodName + ", quantity=" + quantity
				+ ", foodType=" + foodType + ", expiryTime=" + expiryTime + ", location=" + location + ", status="
				+ status + ", donorId=" + donorId + "]";
	}
	
	

}
