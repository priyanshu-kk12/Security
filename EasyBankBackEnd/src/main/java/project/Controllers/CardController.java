package project.Controllers;

import org.springframework.web.bind.annotation.RequestMapping;

public class CardController {

	
	@RequestMapping("/myCard")
	public String getCardDetails()
	{
		return "MyCard";
	}
}
