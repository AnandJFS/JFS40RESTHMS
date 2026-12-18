package com.hms.controller;
import org.springframework.web.bind.annotation.RestController;
import com.hms.service.PatientService;
@RestController
public class PatientController {
	private PatientService service;
	public PatientController(PatientService service) {
		super();
		this.service = service;
	}
	
}
