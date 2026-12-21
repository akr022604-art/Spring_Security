package com.dcl.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.dcl.entity.Customer;

@Service
public class UserDeatilServiceImpl implements UserDetailsService{
	
	@Autowired
	private CustomerRepository crepo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Customer c=crepo.findByEmail(username).orElse(null);
		if(c==null) {
			throw new RuntimeException("user not found");
		}
		return new User(c);
	}

}
