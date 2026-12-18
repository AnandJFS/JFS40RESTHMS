package com.hms.service;
import org.springframework.stereotype.Service;
import com.hms.repository.PatientRepository;
@Service
public class PatientService {
	private PatientRepository repository;
	public PatientService(PatientRepository repository) {
		super();
		this.repository = repository;
	}
	
	
}
