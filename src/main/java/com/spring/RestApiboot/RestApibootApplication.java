package com.spring.RestApiboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;

@SpringBootApplication
@OpenAPIDefinition(info=@Info(title="employee Management Rest API",version="0.0.1",description="A rest Api which performs crud opertaion with employee records",contact=@Contact(name="Deepika",email="deepikam2132004gmail.com")))
public class RestApibootApplication {

	public static void main(String[] args) {
		SpringApplication.run(RestApibootApplication.class, args);
	}

}
