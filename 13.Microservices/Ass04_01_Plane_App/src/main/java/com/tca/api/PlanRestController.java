package com.tca.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tca.entity.PlanEntity;
import com.tca.exception.PlanAlreadyExitsException;
import com.tca.exception.PlanNotFoundException;
import com.tca.service.PlanService;

@RestController
public class PlanRestController {

	@Autowired
	private PlanService planService;
	
	
	@GetMapping("/plan/{id}")
	public ResponseEntity<PlanEntity> fetchById(@PathVariable String id)
	{
		return new ResponseEntity(planService.findById(id),HttpStatus.OK);
	}
	
	@GetMapping("/plan")
	public ResponseEntity<List<PlanEntity>> fetchAllPlan()
	{
		return new ResponseEntity(planService.findAllPlan(),HttpStatus.OK);
	}
	
	@PostMapping("/plan")
	public ResponseEntity<PlanEntity> addPlan(@RequestBody PlanEntity planEntity )
	{
		return new ResponseEntity(planService.addPlan(planEntity),HttpStatus.CREATED);
	}
	
	@PutMapping("/plan")
	public ResponseEntity<PlanEntity> updatePlan(@RequestBody PlanEntity planEntity )
	{
		return new ResponseEntity(planService.updatePlan(planEntity),HttpStatus.CREATED);
	}
	
	@DeleteMapping("/plan/{id}")
	public Boolean removePlan(@PathVariable("id") String planId)
	{
		return planService.removePlan(planId);
	}
	
	@ExceptionHandler(PlanAlreadyExitsException.class)
	public ResponseEntity<String> handlePlanAlreadyExitsException(PlanAlreadyExitsException pl)
	{
		return new ResponseEntity<String>(pl.getMessage(),HttpStatus.CONFLICT);
	}
	
	@ExceptionHandler(PlanNotFoundException.class)
	public ResponseEntity<String> handlePlanNotFoundException(PlanNotFoundException pl)
	{
		return new ResponseEntity<String>(pl.getMessage(),HttpStatus.BAD_REQUEST);
	}
	
	
}
