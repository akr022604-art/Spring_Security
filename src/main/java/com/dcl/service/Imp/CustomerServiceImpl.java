package com.dcl.service.Imp;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.dcl.dto.CustomerDto;
import com.dcl.entity.Customer;
import com.dcl.repository.CustomerRepository;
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

	@Override
	public CustomerDto register(CustomerRegisterRequest request) {
		
		Customer ifExisting= crepo.findByEmail(request.getEmail()).orElse(null);
		if(ifExisting!=null) {
			throw new RuntimeException("User already exist");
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

}
