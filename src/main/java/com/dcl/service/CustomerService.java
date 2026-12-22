package com.dcl.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dcl.dto.CustomerDto;
import com.dcl.request.CustomerLoginRequest;
import com.dcl.request.CustomerRegisterRequest;

@Service

public interface CustomerService {

	public CustomerDto register(CustomerRegisterRequest request);
	
	public CustomerDto login(CustomerLoginRequest request);
	
	public CustomerDto getCustomerById(Integer customerId);
	
	public List<CustomerDto> getAllCustomers();
}
