package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Teacher;

@Service
public interface TeacherService{
	
	  void add(Teacher teacher);
	  List<Teacher>display();
	  

}
