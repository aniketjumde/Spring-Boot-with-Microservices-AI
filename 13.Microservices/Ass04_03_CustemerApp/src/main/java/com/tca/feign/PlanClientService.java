package com.tca.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.tca.entity.PlanEntity;

@FeignClient("PlanApp")
public interface PlanClientService {

	@GetMapping("/plan/{id}")
	public PlanEntity findById(@PathVariable("id") String planId);
}
