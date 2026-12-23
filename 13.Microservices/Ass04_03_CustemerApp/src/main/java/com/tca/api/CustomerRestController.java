package com.tca.api;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tca.entity.CustomerEntity;
import com.tca.entity.PlanEntity;
import com.tca.feign.FriendClientService;
import com.tca.feign.PlanClientService;
import com.tca.model.CustomerResponse;
import com.tca.model.LoginRequest;
import com.tca.service.CustomerService;

@RestController
public class CustomerRestController {
	
	private static final String PLAN_URL ="http://localhost:8080/plan/{id}";
	private static final String FRIEND_URL = "http://localhost:8081/friend/{phoneNumber}";

	@Autowired
	private CustomerService customerService;
	
	@Autowired
	private PlanClientService planClientService;
	
	@Autowired
	private FriendClientService friendClientService;
	
	@PostMapping("/customer/login")
	public boolean loginCustomer(@RequestBody LoginRequest loginRequest)
	{
		return customerService.loginCustomer(loginRequest);
	}
	
	
	@PostMapping("/customer/register")
	public boolean registerCustomer(@RequestBody CustomerEntity customerEntity)
	{
		return customerService.registerCustomer(customerEntity);	
	}
	
	@GetMapping("/customer/profile/{phoneNumber}")
	public CustomerResponse showCustomers(@PathVariable String phoneNumber)
	{
		CustomerResponse custResponse = new CustomerResponse();

		//Set Customer filds
		CustomerEntity customerEntity=customerService.fetchCustomer(phoneNumber); // All Customer Entity with an Password 
		BeanUtils.copyProperties(customerEntity,custResponse); //Copy sum field in to customerResponse
		
		
		//set plan Field - Calling Api Service
		
		PlanEntity planEntity=planClientService.findById(customerEntity.getPlanId());
		BeanUtils.copyProperties(planEntity, custResponse);
		
		// Set Friends  - Calling Friend Service : FRIEND_URL = "http://localhost:8082/friend/{phoneNumber}"
		
		List<Object[]> friends=friendClientService.fetchedAllFriend(customerEntity.getPhoneNumber());
		custResponse.setFriendContactNumbers(friends);
		
		
		return custResponse;
		
	}
}
