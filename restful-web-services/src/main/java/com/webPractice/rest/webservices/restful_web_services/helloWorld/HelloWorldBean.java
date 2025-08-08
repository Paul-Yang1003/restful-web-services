package com.webPractice.rest.webservices.restful_web_services.helloWorld;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HelloWorldBean {
	
	private String message;
	
	public String helloWorldBean(String message) {
		return "helloWorldBean : [" + message + "]";
	}
	
}
