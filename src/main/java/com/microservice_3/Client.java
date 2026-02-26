package com.microservice_3;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "MICROSERVICE-1") // this will interact with microsevcies 1
// we are accessing based on application name not url

public interface Client {
	@GetMapping("/message")
// applying abstract method 
	public String getData(); // method return type here is 'String' which should match
	// from 'MICROSERVICE-1' controller method return type.

// when i will call getData method this will intern make a call @GetMapping MICROSERVICE-1, 
	// so this  invoking should happen with the help of Feign client so we will implement Feign 
	// client by making class 'SECOND CONTROLLER'
}

 