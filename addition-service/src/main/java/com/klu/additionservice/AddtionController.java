package com.klu.additionservice;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/addition")
public class AddtionController {
	
	 @Value("${server.port}")
	    private String port;

	
	@GetMapping("/add/{a}/{b}")
	public String add(@PathVariable int a, @PathVariable int b) {
		return "Response coming from Addition Service 1 on "+port+" : " + (a + b);
	}

}