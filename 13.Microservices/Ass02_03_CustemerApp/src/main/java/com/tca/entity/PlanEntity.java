package com.tca.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity(name="planDetails")
public class PlanEntity {

	@Id
	private String planId;
	private String planName;
	private String description;
	private String validity;
}
