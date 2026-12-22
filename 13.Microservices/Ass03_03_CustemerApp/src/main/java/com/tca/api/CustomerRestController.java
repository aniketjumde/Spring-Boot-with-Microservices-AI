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
import org.springframework.web.client.RestTemplate;

import com.tca.entity.CustomerEntity;
import com.tca.entity.PlanEntity;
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
	private RestTemplate restTemplate;
	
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
		
		String pid=customerEntity.getPlanId();
		
		ResponseEntity<PlanEntity> re=restTemplate.getForEntity(	PLAN_URL,
													PlanEntity.class,
													pid
													);
		PlanEntity plan=re.getBody();
		BeanUtils.copyProperties(plan,custResponse);
		
		// Set Friends  - Calling Friend Service : FRIEND_URL = "http://localhost:8082/friend/{phoneNumber}"
		
		ParameterizedTypeReference<List<Object[]>> typeRef = new ParameterizedTypeReference<List<Object[]>>(){};
				
		String phone = customerEntity.getPhoneNumber();
		ResponseEntity<List<Object[]>> re2 = restTemplate.exchange(	FRIEND_URL,
																	HttpMethod.GET,
																	null,   // No data is sent in Request Body
																	typeRef,
																	phone					
																);
				
				List<Object[]> friends = re2.getBody();
				custResponse.setFriendContactNumbers(friends);
				
				return custResponse;
	}
}
