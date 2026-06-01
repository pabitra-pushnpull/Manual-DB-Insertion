package com.security;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Configuration;

import com.security.model.PatientModel;
import com.security.model.type.BloodGroupType;
import com.security.repository.PatientRepository;

@SpringBootTest
@Configuration
public class MethodsTesting {
	
	@Autowired
	private PatientRepository patientRepository;
	
	@Test
	public void name() {
		List<PatientModel> data = patientRepository.findByBloodGroup(BloodGroupType.O_POSITIVE );
		
		
		System.out.println("====================    STARTED    =====================\n\n\n");
		
		for(PatientModel p : data) {
			System.out.println("Patient Name ->  " + p);
			
			System.out.println("----------------------------------------       &&       ----------------------------------");
		}
		
	}
	
}
