package com.dcl.repository;

import java.util.Collection;
import java.util.Collections;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.dcl.entity.Customer;

public class User implements UserDetails {
	
	private Customer customer;
	User(Customer customer){
		this.customer=customer;
	}
	


	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		return Collections.EMPTY_LIST;
	}


	@Override
	public @Nullable String getPassword() {
		// TODO Auto-generated method stub
		return customer.getPassword();
	}


	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return customer.getEmail();
	}

}
