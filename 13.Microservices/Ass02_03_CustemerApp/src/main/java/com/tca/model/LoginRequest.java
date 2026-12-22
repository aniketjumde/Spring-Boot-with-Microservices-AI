package com.tca.model;

import lombok.Data;

@Data
public class LoginRequest {

	private String phoneNumber;
	private String password;
}
