package com.dcl.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dcl.dto.CustomerDto;
import com.dcl.request.CustomerLoginRequest;
import com.dcl.request.CustomerRegisterRequest;
import com.dcl.response.ApiResponse;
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
		ApiResponse response=new ApiResponse<>("Register Successfull", dto, HttpStatus.OK);
		return ResponseEntity.ok().body(response);
		
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody CustomerLoginRequest request){
		
		CustomerDto dto=cservice.login(request);
		ApiResponse response=new ApiResponse<>("login Successfull", dto, HttpStatus.OK);
		return  ResponseEntity.ok().body(response);
		
	}

}
