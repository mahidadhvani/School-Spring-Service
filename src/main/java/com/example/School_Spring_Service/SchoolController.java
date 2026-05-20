package com.example.School_Spring_Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/school")
public class SchoolController {
	
	@Autowired
	private SchoolService schoolService;
	@PostMapping   
	public ResponseEntity<School> addSchool(@RequestBody School school){
		School addSchool=schoolService.addSchool(school);
		return ResponseEntity.ok(school);
				
	}
	
	@GetMapping   
	public List<School> showData(){
		return schoolService.showAlldata();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<School>fetcByid(@PathVariable Long id){
		School school=schoolService.findByid(id);
		
		if(school !=null) {
			return ResponseEntity.ok(school);
		}
		else {
			return ResponseEntity.notFound().build();
		}
		
		
	}

}
