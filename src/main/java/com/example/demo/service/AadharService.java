package com.example.demo.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.AadharDTO;
import com.example.demo.entity.Aadhar;
import com.example.demo.repository.AadharRepository;

@Service
public class AadharService {

	@Autowired
	AadharRepository aadharRepository;

	@Autowired
	ModelMapper modelMapper;

	public AadharDTO getAadharData(int employeeId) {

		Aadhar aadhar = aadharRepository.findByEmployeeId(employeeId);
		AadharDTO aadharDTO = modelMapper.map(aadhar, AadharDTO.class);
		return aadharDTO;

	}

}
