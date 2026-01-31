package com.studentdetails.StudentsService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studentdetails.StudentsDAO.StudentDAO;
import com.studentdetails.entity.Student.Student;
@Service
public class StudentService {
@Autowired
StudentDAO sd;
	public String put(List<Student> s) {
		return sd.put(s);
	}
	public List<Student> get() {
		return sd.get();
	}
	public Student find(int a) {
		return sd.find(a);
	}
	public String delete(int a) {
		return sd.delete(a);
	}
	public String update( Student s,int a) {
		return sd.update(s,a);
	}

}
