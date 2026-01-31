package com.studentdetails.StudentsDAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.studentdetails.StudentsRepository.StudentRepository;
import com.studentdetails.entity.Student.Student;
@Repository
public class StudentDAO {
@Autowired
StudentRepository sr;
	public String put(List<Student> s) {
		sr.saveAll(s);
		return "Registered Successfully";
	}
	public List<Student> get() {
		return sr.findAll();
	}
	public Student find(int a) {
		return sr.findById(a).get();
	}
	public String delete(int a) {
		sr.deleteById(a);
		return "Deleted Successfully";
	}
	public String update(Student s,int a) {
	    Student x=sr.findById(a).get();
	    x.setAge(s.getAge());
	    x.setAttendance(s.getAttendance());
	    x.setCourse(s.getCourse());
	    x.setGender(s.getGender());
	    x.setName(s.getName());
	    x.setRollNumber(s.getRollNumber());
	    sr.save(x);
		return "Updated Successfully";
	}

}
