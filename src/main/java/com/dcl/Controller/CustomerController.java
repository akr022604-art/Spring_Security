package com.dcl.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dcl.dto.CustomerDto;
import com.dcl.request.CustomerRegisterRequest;
import com.dcl.service.CustomerService;
import com.dcl.service.Imp.CustomerServiceImpl;
import org.springframework.web.bind.annotation.PostMapping;


@RestController
@RequestMapping("/api/auth")
public class CustomerController {
	
	
	@Autowired
	private CustomerService cservice;
	
	@Autowired
	private UserDetailsService uservice;
	
	
	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody CustomerRegisterRequest request ){
		
		CustomerDto dto=cservice.register(request);
		return ResponseEntity.ok(dto);
		
	}

}
