package project.Controllers;

import org.springframework.web.bind.annotation.RequestMapping;

public class NoticeController {

	
	@RequestMapping("/myNotice")
	public String getNoticeDetails()
	{
		return "MyNotice";
	}
}
