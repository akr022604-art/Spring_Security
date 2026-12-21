package com.dcl.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
	
	@RequestMapping("/demo")
	public String Demo() {
		return "Welcome";
	}

	@RequestMapping("/welcome")
	public String welcome() {
		return "Welcome to Spring Security";
	}
	
	@RequestMapping("/login1")
	public String login() {
		return "Login  to Spring Security";
	}
	
	@RequestMapping("/logout1")
	public String logout1() {
		return "Logout from Spring Security";
	}
	
	@RequestMapping("/home")
	public String home() {
		return "Welcome to Home Page";
	}
}
