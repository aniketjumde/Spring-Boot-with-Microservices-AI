package com.tca.service;

import java.util.List;

import com.tca.entity.PlanEntity;

public interface PlanService {
	
	public PlanEntity findById(String planId);
	public List<PlanEntity> findAllPlan();
	public PlanEntity addPlan(PlanEntity planEntity);
	public Boolean removePlan(String planId);
	public PlanEntity updatePlan(PlanEntity planEntity);
}
