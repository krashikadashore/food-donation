package com.food.repository;

import org.springframework.data.repository.CrudRepository;

import com.food.pojo.FoodDonation;

public interface FoodDonationRepository  extends CrudRepository<FoodDonation, Integer> {

}
