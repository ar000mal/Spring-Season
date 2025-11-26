package com.example.myapp.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;

@Controller
public class HellloWorldController {
	@GetMapping("/hello")
	public String hello() {
		return "HelloWorld";
	}
}