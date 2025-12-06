package com.project.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

	
	@RequestMapping("/welcome")
	public String getWelcome()
	{
		return "Springboot Application Without Security";
	}
}
