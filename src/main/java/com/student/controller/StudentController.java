package com.student.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.entity.Student;
import com.student.repo.StudentRepository;

@RestController
@RequestMapping("/students")
public class StudentController {
	
	  @Autowired
	    private StudentRepository repo;

	    @PostMapping("add-student")
	    public Student addStudent(@RequestBody Student student) {
	    	return repo.save(student);
	    }
	    
	    @GetMapping
	    public List<Student> getAll() {
	        return repo.findAll();
	    }

}
