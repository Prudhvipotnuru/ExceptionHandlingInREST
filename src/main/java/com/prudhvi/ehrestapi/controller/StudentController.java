package com.prudhvi.ehrestapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.prudhvi.ehrestapi.exception.StudentNotFoundException;

@RestController
public class StudentController {

	@GetMapping("/{id}")
	public String get(@PathVariable Integer id) throws StudentNotFoundException {
		if(id>100) {
			return "depp";
		}else {
			throw new StudentNotFoundException("Student not found");
		}
	}
}
