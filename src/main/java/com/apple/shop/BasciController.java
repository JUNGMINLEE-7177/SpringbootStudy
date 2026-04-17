package com.apple.shop;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import java.util.Calendar;

@Controller
public class BasciController {
	@GetMapping("/")
	String hello() {
		return "index.html";
	}
	
	@GetMapping("/date")
	@ResponseBody
	String date() {
		Calendar now = Calendar.getInstance();
		//int year = now.get)
		String year = "2020";
		return year;
	}
	
	@GetMapping("/mypage")
	@ResponseBody
	String mypage() {
		return "mypage";
	}


}
