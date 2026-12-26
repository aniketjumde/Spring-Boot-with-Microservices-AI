package com.tca.feign;

import java.util.Collections;
import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="FriendApp",
			 fallback = FriendClientServiceImp.class
			)
public interface FriendClientService {

	@GetMapping("friend/{phoneNumber}")
	public List<Object[]> fetchedAllFriend(@PathVariable("phoneNumber")String phoneNumber);
}

@Component
class FriendClientServiceImp implements FriendClientService
{

	@Override
	public List<Object[]> fetchedAllFriend(String phoneNumber) {
		
		 System.out.println( "Circuit Breaker Activated! FriendApp is unavailable.");

		 return Collections.emptyList();
	}
	
}