package com.food.daoimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.food.dao.UserInfoDao;
import com.food.pojo.UserInfo;
import com.food.repository.UserInfoRepository;

import jakarta.transaction.Transactional;
@Transactional
@Repository
public class UserInfoDaoImpl implements UserInfoDao
{
	@Autowired
	private UserInfoRepository urepository;
	
	@Override
	public UserInfo checkUserCredential(UserInfo u)
	{
		try
		{
			Optional<UserInfo> op=urepository.findByEmail(u.getEmail());
			if(op.isPresent())
			{
				op.get().getPassword().equals(u.getPassword());
				return op.get();
			}
			else
				return null;
		}catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

		
	

	@Override
	@Transactional
	public boolean addnewuser(UserInfo u) {
		try
		{
			Optional<UserInfo>op=urepository.findById(u.getUserName());
			if(op.isPresent())
			{
				return false;
			}else
				urepository.save(u);
			return true;
		}catch (Exception e) {
		e.printStackTrace();
		return false;
		}
	}
	
	@Override
   public	List<UserInfo> getAllusers()
   {
	try
	{
	return (List<UserInfo>) urepository.findAll();
		
	}catch (Exception e) {
		e.printStackTrace();
		return null;
	}
}

	@Override
public UserInfo getUserByName(String username)
{
	try
	{
	Optional<UserInfo> op =	urepository.findByUsername(username);
	
	if(op.isPresent())
	{
		return op.get();
	}else
		return null;
	}catch (Exception e) {
	   e.printStackTrace();
	   return null;
	}
}

}
