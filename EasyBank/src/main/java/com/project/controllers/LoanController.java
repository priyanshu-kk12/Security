package com.project.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class LoanController {

	
	@RequestMapping("/myLoan")
	public String getLoanDetails()
	{
		return "MyLoan";
	}
}
