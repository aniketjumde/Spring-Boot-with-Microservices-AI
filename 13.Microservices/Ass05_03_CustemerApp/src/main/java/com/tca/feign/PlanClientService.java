package com.tca.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.tca.entity.PlanEntity;

@FeignClient(name="PlanApp",
			 fallback=PlanClientServiceImpl.class
			)
public interface PlanClientService {

	@GetMapping("/plan/{id}")
	public PlanEntity findById(@PathVariable("id") String planId);
}

@Component
class PlanClientServiceImpl implements PlanClientService
{

	@Override
	public PlanEntity findById(String planId) {

		System.out.println("Circuit Breaker Is Activate,PlanService is Unavailable");
		return new PlanEntity();
	}
	
}