package com.dcl.request;

import lombok.Data;

@Data
public class CustomerRegisterRequest {

	private String name;
	
	private String email;
	
	private String password;
}
