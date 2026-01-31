package com.studentdetails.StudentsRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.studentdetails.entity.Student.Student;

public interface StudentRepository  extends JpaRepository<Student, Integer>{

}
