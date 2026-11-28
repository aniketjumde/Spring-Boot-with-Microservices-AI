package com.tca.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="emp")
@Entity
public class Employee implements Serializable{

	@Id
	private Integer empno;
	private String ename;
	private Double esalary;
	private Integer deptNo;
}
