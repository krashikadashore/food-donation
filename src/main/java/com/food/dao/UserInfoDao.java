package com.food.dao;

import java.util.List;

import com.food.pojo.UserInfo;

public interface UserInfoDao 
{
	boolean addnewuser(UserInfo u);
	UserInfo checkUserCredential(UserInfo u);
	List<UserInfo> getAllusers();
	UserInfo getUserByName(String username);
	

}
