package com.tca.entity;

import java.io.Serializable;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection="emp")
public class Employee implements Serializable{

	@Id
	private Integer empno;
	private String ename;
	private Double esalary;
	private Integer deptNo;
}
