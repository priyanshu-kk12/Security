package com.project.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class NoticeController {

	
	@RequestMapping("/myNotice")
	public String getNoticeDetails()
	{
		return "MyNotice";
	}
}
