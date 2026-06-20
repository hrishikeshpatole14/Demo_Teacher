package com.example.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.TeacherRepository;
import com.example.demo.model.Teacher;


@Service
public class TeacherServiceImpl implements TeacherService {

	@Autowired
	private TeacherRepository tr;
	
	
	@Override
	public void add(Teacher teacher) {
		tr.save(teacher);
		
		

	}

	@Override
	public List<Teacher> display() {
		
		return tr.findAll();
	}

}
