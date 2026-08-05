package com.klu.multiplicationservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/multiplication")
public class MultiplicationController {
	
	@GetMapping("/multiply/{a}/{b}")
	public String multiply(@PathVariable int a, @PathVariable int b) {
		return "Product of "+a+" and "+b+" is :"+(a * b);
	}

}