package com.tca.model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerResponse {

	private String phoneNumber;
	private String username;
	private String email;
	private String planId;
	
	private String planName;
	private String description;
	private String validity;
	private List<Object[]> friendContactNumbers;
	
}
