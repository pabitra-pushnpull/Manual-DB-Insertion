package com.security.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.security.model.PatientModel;
import com.security.model.type.BloodGroupType;

@Repository
public interface PatientRepository extends JpaRepository<PatientModel, Long>{

//	PatientModel findByName(String patient_name);
	
	
//	Method Query
	PatientModel findByName(String name);
	
//	Method Query
	Optional<PatientModel> findByNameAndGender(String name, String gender);
	
	
//	List<PatientModel> findByNameAndGender(String name, String gender);
	
	@Query("SELECT pm FROM PatientModel pm WHERE pm.bloodGroup = ?1")
	List<PatientModel> findByBloodGroup(@Param(value = "O_POSITIVE") BloodGroupType bloodGroup);
}
