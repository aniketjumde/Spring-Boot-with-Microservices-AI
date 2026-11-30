package com.tca;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class Ass01EmployeeRestCrudWithRedisCachingAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(Ass01EmployeeRestCrudWithRedisCachingAppApplication.class, args);
	}

}
