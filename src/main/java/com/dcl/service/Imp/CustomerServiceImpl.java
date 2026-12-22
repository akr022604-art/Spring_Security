package com.dcl.service.Imp;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.dcl.dto.CustomerDto;
import com.dcl.entity.Customer;
import com.dcl.exception.AppException;
import com.dcl.repository.CustomerRepository;
import com.dcl.request.CustomerLoginRequest;
import com.dcl.request.CustomerRegisterRequest;
import com.dcl.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {
	
	@Autowired
	private CustomerRepository crepo;
	
	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private PasswordEncoder encoder;
   
	@Autowired
	private AuthenticationManager authMang;
	
	@Autowired
	private AuthenticationProvider authprov;
	
	
	@Override
	public CustomerDto register(CustomerRegisterRequest request) {
		
		Customer ifExisting= crepo.findByEmail(request.getEmail()).orElse(null);
		if(ifExisting!=null) {
			throw new AppException("User Already Exist", HttpStatus.CONFLICT);
		}
		Customer c=mapper.map(request, Customer.class);
		c.setPassword(encoder.encode(c.getPassword()));
		c=crepo.save(c);
		return mapper.map(c, CustomerDto.class);
	}

	@Override
	public CustomerDto getCustomerById(Integer customerId) {
		
		Customer c=crepo.findById(customerId).orElse(null);
		if(c==null) {
			throw new RuntimeException("User not found");
		}
		
		return mapper.map(c, CustomerDto.class);
	}

	@Override
	public List<CustomerDto> getAllCustomers() {
		
		return crepo.findAll()
				     .stream()
				     .map(c->mapper.map(c,CustomerDto.class))
				     .toList();
	}

	@Override
	public CustomerDto login(CustomerLoginRequest request) {
		Customer c=crepo.findByEmail(request.getEmail()).orElseThrow(()->new AppException("User not found",HttpStatus.NOT_FOUND));
		if(!encoder.matches(request.getPassword(), c.getPassword())) {
			throw new AppException("Incorrcet Password", HttpStatus.BAD_REQUEST);
		}
		UsernamePasswordAuthenticationToken token=new UsernamePasswordAuthenticationToken(request.getEmail(),request.getPassword());
		
		Authentication auth=authMang.authenticate(token);
		if(!auth.isAuthenticated()) {
			throw new AppException("Authentication failed", HttpStatus.UNAUTHORIZED);
		}
		return mapper.map(c, CustomerDto.class);
	}

}
