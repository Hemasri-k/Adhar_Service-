package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Aadhar;
@Repository
public interface AadharRepository extends JpaRepository<Aadhar, Integer>{

	
	
	public Aadhar findByEmployeeId(int employeeId);
}
