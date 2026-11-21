package com.tca.runners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class MyRunners implements ApplicationRunner {

	@Autowired
    private JdbcTemplate jdbcTemplate;

	
	@Override
	public void run(ApplicationArguments args) throws Exception {
		// TODO Auto-generated method stub
		   BCryptPasswordEncoder bCrypt=new BCryptPasswordEncoder();

	        String insert_user_query="INSERT INTO users (username,password,enabled) VALUES (?,?,?)";
	        String insert_authorities_query="INSERT INTO authorities (username,authority) VALUES (?,?)";

	        jdbcTemplate.update(insert_user_query,"sachin",bCrypt.encode("sachin@123"),true);
	        jdbcTemplate.update(insert_user_query,"rutik",bCrypt.encode("rutik@123"),true);
	        jdbcTemplate.update(insert_user_query,"yash",bCrypt.encode("yash@123"),false);

	        jdbcTemplate.update(insert_authorities_query,"sachin","ROLE_ADMIN");
	        jdbcTemplate.update(insert_authorities_query,"rutik","ROLE_MANAGER");
	        jdbcTemplate.update(insert_authorities_query,"yash","ROLE_MANAGER");		
	        
	        System.out.println("User Details is Added Successfully !!!");
	}

}
