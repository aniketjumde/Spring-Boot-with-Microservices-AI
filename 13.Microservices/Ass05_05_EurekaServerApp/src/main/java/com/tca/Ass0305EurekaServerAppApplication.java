package com.tca;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class Ass0305EurekaServerAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(Ass0305EurekaServerAppApplication.class, args);
	}

}
