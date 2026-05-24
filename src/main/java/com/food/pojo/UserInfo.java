package com.food.pojo;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="userinfo")
public class UserInfo {
	
	private String username;
	private String email;
	private String password;
	private String role;  //admin,donar,ngo
	private String contactno;
	private String address;
	public UserInfo() {
		super();
	}
	
	public UserInfo( String username, String email, String password, String role, String contactno, String address) {
		super();
		
		this.username = username;
		this.email = email;
		this.password = password;
		this.role = role;
		this.contactno = contactno;
		this.address = address;
	}


	public String getUserName() {
		return username;
	}

	public void setUserName(String username) {
		this.username = username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getContactno() {
		return contactno;
	}

	public void setContactno(String contactno) {
		this.contactno = contactno;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "UserInfo [ username=" + username + ", email=" + email + ", password=" + password + ", role="
				+ role + ", contactno=" + contactno + ", address=" + address + "]";
	}

	

}
