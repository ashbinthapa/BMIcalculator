package com.cct.bmi_webservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BmiWebserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(BmiWebserviceApplication.class, args);
		System.out.println("BMI Web Service started!");

	}

}
