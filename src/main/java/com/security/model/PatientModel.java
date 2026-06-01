package com.security.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.security.model.type.BloodGroupType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;
import lombok.ToString;

@Entity
@Data
@ToString
@Table(name = "patient_table",uniqueConstraints = {
							@UniqueConstraint(name = "unique_patient_email", columnNames = {"email"}),
							@UniqueConstraint(name = "unique_patient_name_birth_date", columnNames = {"name","birth_date"})},
		indexes = {@Index(name = "idx_patient_birth_date", columnList = "birth_date")})
public class PatientModel {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(nullable = false,unique = true)
	private Long patient_id;
	
	@Column(nullable = false, length = 40)
	private String name;
	
	@ToString.Exclude
	private LocalDate birth_date;
	
	@Column(nullable = false, unique = true)
	private String email;
	
	private String gender;
	
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime createdAt;
	
	@Enumerated(EnumType.STRING)
	private BloodGroupType bloodGroup;
	
	
	
}
