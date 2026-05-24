package com.food.pojo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="ngo")
public class Ngo
{
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
    private int	ngoId;
    private String ngoName;
    private String	contactPerson;
    private String phone;
    private String address;
	public Ngo() {
		super();
	}
	public Ngo(String ngoName, String contactPerson, String phone, String address) {
		super();
		
		this.ngoName = ngoName;
		this.contactPerson = contactPerson;
		this.phone = phone;
		this.address = address;
	}
	
	public String getNgoName() {
		return ngoName;
	}
	public void setNgoName(String ngoName) {
		this.ngoName = ngoName;
	}
	public String getContactPerson() {
		return contactPerson;
	}
	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "Ngo [ngoId=" + ngoId + ", ngoName=" + ngoName + ", contactPerson=" + contactPerson + ", phone=" + phone
				+ ", address=" + address + "]";
	}
 
    
}
