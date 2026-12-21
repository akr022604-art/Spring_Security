package com.dcl.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.Changelog.Timestamp;
import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PreUpdate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Customer {

	@Id
	@GeneratedValue(strategy =  GenerationType.IDENTITY)
	private Integer customerId;
	
	private String name;
	
	@Column(unique = true ,nullable = false)
	private String email;
	
	@Column(nullable=false)
	private String password;
	
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime creationTime;
	
	private LocalDateTime modifiedAt;
	
	@PreUpdate
	public void setmodifiedAt() {
		this.modifiedAt=LocalDateTime.now();
	}
	
	
	
}
