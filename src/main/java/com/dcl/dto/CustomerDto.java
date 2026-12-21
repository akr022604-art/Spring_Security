package com.dcl.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class CustomerDto {

	private Integer CustomerId;
	
	private String name;
	
	private String email;
	
	private LocalDateTime createdAt;
}
