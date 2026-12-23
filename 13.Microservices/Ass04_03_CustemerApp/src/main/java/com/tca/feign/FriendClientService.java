package com.tca.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient("FriendApp")
public interface FriendClientService {

	@GetMapping("friend/{phoneNumber}")
	public List<Object[]> fetchedAllFriend(@PathVariable("phoneNumber")String phoneNumber);
}
