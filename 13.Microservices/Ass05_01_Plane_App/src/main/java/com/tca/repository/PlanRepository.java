package com.tca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tca.entity.PlanEntity;

public interface  PlanRepository extends JpaRepository<PlanEntity, String> {

}
