package com.food.controller;

import org.springframework.web.bind.annotation.GetMapping;

public class LoginController 
{
	 @GetMapping("/")
	    public String showIndexPage() {
	        return "index";   // index.jsp open hoga
	    }

}
