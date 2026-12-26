package com.tca.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tca.entity.PlanEntity;
import com.tca.exception.PlanAlreadyExitsException;
import com.tca.exception.PlanNotFoundException;
import com.tca.repository.PlanRepository;

@Service("planService")
public class PlanServiceImp implements PlanService {

	@Autowired
	private PlanRepository planRepository;

	@Override
	public PlanEntity findById(String planId) {

		PlanEntity plan=planRepository.findById(planId).get();
		if(plan==null)
		{
			throw new PlanNotFoundException("Plan is Not Found ");
		}
		return plan;
	}

	@Override
	public List<PlanEntity> findAllPlan() {

		List<PlanEntity> planList=planRepository.findAll();
		
		if(planList.isEmpty())
		{
			throw new PlanNotFoundException("Plan is Not Found ");
		}
		
		return planList;
	}

	@Override
	public PlanEntity addPlan(PlanEntity planEntity) {

	    if (planRepository.existsById(planEntity.getPlanId())) {
	        throw new PlanAlreadyExitsException("Plan Already Exists");
	    }

	    return planRepository.save(planEntity);
	}

	@Override
	public Boolean removePlan(String planId) {

		if(planRepository.existsById(planId))
		{
			planRepository.deleteById(planId);
			return true;
		}
		else
		{
			return false;
		}
		
	}

	@Override
	public PlanEntity updatePlan(PlanEntity planEntity) {

	    if (planRepository.existsById(planEntity.getPlanId())) {
	        return planRepository.save(planEntity);
	    }

	    throw new PlanNotFoundException("Plan Not Found");
	}
	
	
}
