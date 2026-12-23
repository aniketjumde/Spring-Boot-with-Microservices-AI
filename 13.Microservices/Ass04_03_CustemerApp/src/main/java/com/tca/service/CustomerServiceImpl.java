package com.tca.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tca.entity.CustomerEntity;
import com.tca.model.LoginRequest;
import com.tca.repository.CustomerRepository;

@Service("customerService")
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public boolean loginCustomer(LoginRequest loginRequest) {

        int count = customerRepository.checkCustomer(
                loginRequest.getPhoneNumber(),
                loginRequest.getPassword()
        );

        return count > 0;
    }

    @Override
    public boolean registerCustomer(CustomerEntity customerEntity) 
    {

        if (customerRepository.existsById(customerEntity.getPhoneNumber())) 
        {
            return false; // Customer already exists
        }

        customerRepository.save(customerEntity);

        return true; // Customer registered successfully
    }
    
    public CustomerEntity fetchCustomer(String phoneNumber)
	{
		return customerRepository.findById(phoneNumber).get();
	}
}