package com.example.SpringDemo;

import com.example.SpringDemo.service.ApplyConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringDemoApplication  {


	public static void main(String[] args) {
		SpringApplication.run(SpringDemoApplication.class, args);

	}


}
