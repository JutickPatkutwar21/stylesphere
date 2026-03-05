package com.lucky.stylesphere;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = "com.lucky.stylesphere.entities")
public class StylesphereApplication {

	public static void main(String[] args) {
		SpringApplication.run(StylesphereApplication.class, args);
	}

}
