 package com.prep;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping(value="/onesoft")
public class MyController {

	@GetMapping(value = "/getStudent")
	public String stu() {
		return "This is Student";
	}
	
	
	@GetMapping(value = "/getTrainer")
	public String tra() {
		return "This is Trainer";
	}
	
	@GetMapping(value = "/getManager")
	public String man() {
		return "This is Manager";
	}
	
}
