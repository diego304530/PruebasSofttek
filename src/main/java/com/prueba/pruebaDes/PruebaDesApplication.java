package com.prueba.pruebaDes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class PruebaDesApplication {

	public static void main(String[] args) {
		SpringApplication.run(PruebaDesApplication.class, args);
	}

}
