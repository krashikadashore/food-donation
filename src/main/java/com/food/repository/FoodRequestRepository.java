package com.food.repository;

import org.springframework.data.repository.CrudRepository;

import com.food.pojo.FoodRequest;

public interface FoodRequestRepository extends CrudRepository<FoodRequest, Integer>{

}
