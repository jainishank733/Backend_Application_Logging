package com.backend.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Controller
@RestController
@RequestMapping("/home")
public class HomeController {
	
	private Logger logger = LoggerFactory.getLogger(HomeController.class);

	@GetMapping 
	public String home(@RequestParam(defaultValue = "default value", required = false) String value) {
		
		
		
		// not recommended
	    // System.out.println("api calling: home");
		
		logger.info("This is api calling {}", value);
		logger.debug("This is debug message {}", value);
		logger.error("This is error message {}", value);
		logger.warn("This is warn message {}", value);
		logger.trace("This is trace message {}", value);
		
		return "This is home api";
	}
	
}
