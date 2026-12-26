package com.tca.service;

import com.tca.entity.CustomerEntity;
import com.tca.model.LoginRequest;

public interface CustomerService {

	public boolean loginCustomer(LoginRequest loginRequest);
	public boolean registerCustomer(CustomerEntity customerEntity);
    public CustomerEntity fetchCustomer(String phoneNumber);

}
