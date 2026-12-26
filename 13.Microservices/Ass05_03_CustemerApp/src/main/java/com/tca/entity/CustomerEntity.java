package com.tca.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity(name="customer")
public class CustomerEntity {

	@Id
	private String phoneNumber;
	private String username;
	private String password;
	private String email;
	private String planId;
}
