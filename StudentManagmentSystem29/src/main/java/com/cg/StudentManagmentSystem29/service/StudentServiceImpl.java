package com.cg.StudentManagmentSystem29.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.StudentManagmentSystem29.entity.Student;
import com.cg.StudentManagmentSystem29.repo.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {
	@Autowired
    StudentRepository repo;
	@Override
	public List<Student> getAllStudents() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public Student getStudentgetById(Long id) {
		// TODO Auto-generated method stub
		return repo.findById(id).get();
	}

	@Override
	public void saveStudent(Student student) {
		// TODO Auto-generated method stub
		repo.save(student);
		
	}

	@Override
	public void deleteStudent(Long id) {
		// TODO Auto-generated method stub
		
	}

}
