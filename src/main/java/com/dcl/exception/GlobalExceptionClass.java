package com.dcl.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.cloudinary.http5.api.Response;
import com.dcl.response.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionClass {

	public ResponseEntity<?> handleAppException(AppException exception){
		ApiResponse response=new ApiResponse<>(exception.getMessage(),null,exception.getHttpStatus());
		
		return new ResponseEntity<>(response,exception.getHttpStatus());
	}
}
