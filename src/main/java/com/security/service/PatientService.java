package com.security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.security.model.PatientModel;
import com.security.repository.PatientRepository;
import com.security.response.PatientResponseWrapper;

import jakarta.transaction.Transactional;

@Service
public class PatientService {
	
	@Autowired
	private PatientRepository patientRepository;
	
	@Transactional
	public PatientModel getPatientById(Long id) {
		
		PatientModel p1 = patientRepository.findById(id).orElseThrow();
		
		PatientModel p2 = patientRepository.findById(id).orElseThrow();
		
		System.out.println(p1 == p2);
		
		p1.setName("Krishna_Radhe");
		
		return p1;
	}
	
	
	public ResponseEntity<?> getByNameGender(String name, String gender) {
		PatientModel dataFound = patientRepository.findByNameAndGender(name, gender).orElseThrow(()-> new RuntimeException("Patient not found for name " + name + " and gender " + gender + " !"));
		
		PatientResponseWrapper rw = new PatientResponseWrapper();
		rw.setData(dataFound);
		rw.setMessage("Data found !");
		
		return new ResponseEntity<>(rw, HttpStatus.FOUND);
	}
	
	
	
}
