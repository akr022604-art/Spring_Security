package com.dcl.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.dcl.service.Imp.CustomerServiceImpl;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	
	 private UserDetailsService uservice;
	 
	 public SecurityConfig( UserDetailsService uservice) {
		 this.uservice=uservice;
	 }
	 
	 
	@Bean
	public SecurityFilterChain httpSecurity(HttpSecurity request) {
		
		request.csrf(csrf->csrf.disable());
		
		 request.authorizeHttpRequests(req -> req

			        // Swagger URLs
			        .requestMatchers(
			            "/v3/api-docs/**",
			            "/swagger-ui/**",
			            "/swagger-ui.html"
			        ).permitAll()

			        // Public authentication APIs
			        .requestMatchers(
			            "/api/auth/register",
			            "/api/auth/login"
			        ).permitAll()

			        // All remaining URLs require authentication
			        .anyRequest().authenticated());
		request.formLogin(Customizer.withDefaults())
		.httpBasic(Customizer.withDefaults());
		
		
		return request.build();
		
	}
	
	@Bean
	public AuthenticationManager getAuthentication(AuthenticationConfiguration config) {

		return  config.getAuthenticationManager();
	}
	
	@Bean
	public AuthenticationProvider getProvider() {
		
		DaoAuthenticationProvider provider=new DaoAuthenticationProvider(uservice);
		
		provider.setPasswordEncoder(encodePassword());
		
		return provider;
	}
	
	@Bean
	public PasswordEncoder encodePassword() {
		return new BCryptPasswordEncoder();
		
	}
}
