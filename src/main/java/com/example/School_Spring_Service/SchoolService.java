package com.example.School_Spring_Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SchoolService {
	
	@Autowired
	private SchoolRepository schoolRepository;
	
	//Add school data
	public School addSchool(School school) {
		return schoolRepository.saveAndFlush(school);
	}
	
	//Show all data
	public List<School> showAlldata(){
		return schoolRepository.findAll();
	}
	
	//Show data by id
	public School findByid(Long id) {
		return schoolRepository.findById(id).orElse(null);
	}

}
