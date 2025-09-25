package com.cg.StudentManagmentSystem29.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cg.StudentManagmentSystem29.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long>{
	

}
