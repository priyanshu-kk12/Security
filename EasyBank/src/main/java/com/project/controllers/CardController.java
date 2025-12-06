package com.project.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class CardController {

	
	@RequestMapping("/myCard")
	public String getCardDetails()
	{
		return "MyCard";
	}
}
