package com.tca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.tca.entity.CustomerEntity;

public interface CustomerRepository extends JpaRepository<CustomerEntity, String> {

	@Query(value = "SELECT COUNT(*) FROM customer WHERE phone_number = :phoneNumber AND password = :password", nativeQuery = true)
	public int checkCustomer(@Param("phoneNumber") String phoneNumber,
	                         @Param("password") String password);
}
