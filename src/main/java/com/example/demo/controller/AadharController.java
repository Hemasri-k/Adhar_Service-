package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.AadharDTO;
import com.example.demo.service.AadharService;

@RestController
public class AadharController {
	
	@Autowired
	AadharService aadharService;

	@GetMapping("/aadhar/{employeeId}")
	public AadharDTO getAadharData(@PathVariable("employeeId") int employeeId) {
		AadharDTO aadharDTO = aadharService.getAadharData(employeeId);
		return aadharDTO;
	}
}
