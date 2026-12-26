package com.tca;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class Ass0204ConfigServerAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(Ass0204ConfigServerAppApplication.class, args);
	}

}
