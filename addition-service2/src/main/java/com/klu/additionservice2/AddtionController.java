package com.klu.additionservice2;

import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/addition")
public class AddtionController {
	
	private final Environment environment;

	AddtionController(Environment environment) {
		this.environment = environment;
	}
	
	@GetMapping("/add/{a}/{b}")
	public String add(@PathVariable int a, @PathVariable int b) {
		return "Response coming from Addition Service 2 microcontroller "+environment.getProperty("local.server.port")+" :"+(a + b);
	}

}