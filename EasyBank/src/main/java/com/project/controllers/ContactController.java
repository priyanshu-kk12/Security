package com.project.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class ContactController {

	
	@RequestMapping("/myContact")
	public String getContactDetails()
	{
		return "MyContact";
	}
}
