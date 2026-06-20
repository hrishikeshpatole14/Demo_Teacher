package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.TeacherService;
import com.example.demo.model.Teacher;

@RestController
public class TeacherController {
	
	
	
	@Autowired
	private TeacherService ts;
	
	
    @GetMapping("display")
	
    public List<Teacher> displayTeacher(){
		return ts.display();
	} 
	
	@PostMapping("add")
	
	public void add(Teacher teacher) {
		 ts.add(teacher);
	}
	
	
	}
