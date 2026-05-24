package com.food.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.food.pojo.UserInfo;

public interface UserInfoRepository extends CrudRepository<UserInfo, Integer> 
{
	Optional<UserInfo> findByEmail(String email);

	Optional<UserInfo> findByUsername(String username);

}
