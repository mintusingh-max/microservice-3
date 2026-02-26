package com.microservice_3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecondController {

	@Autowired
	private Client client; // doing dependency injection for Feign client 
	
	@GetMapping("/fromsecondcontroller")
	// when i will call microsevcies3  via http://localhost:8085/fromsecondcontroller
	// this method 'getMessageFromMicroservices1' will intern(client.getData()) call MICROSERVICE-1
	public String getMessageFromMicroservices1() {
		return client.getData();
	} // when i wii call this client.getData method this will call @GetMapping("/message"), 
	// & GetMapping will return form MICROSERVICE-1 
}
