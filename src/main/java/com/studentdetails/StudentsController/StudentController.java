package com.studentdetails.StudentsController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.studentdetails.StudentException.AgeNotValidException;
import com.studentdetails.StudentsService.StudentService;
import com.studentdetails.entity.Student.Student;

@RestController
public class StudentController {
@Autowired
StudentService ss;
@PostMapping (value="PutAll")
public String put (@RequestBody List<Student> s) throws AgeNotValidException {
	for(Student x:s)
	{
	if(x.getAge()<18)
	{
		throw new AgeNotValidException("Age must Above 18");
	}
}

	  return ss.put(s);
	 }
 

@GetMapping (value="GetAll")
public List<Student> get(){
	return ss.get();
}
@GetMapping (value="Find/{a}")
public Student find (@PathVariable int a) {
	return ss.find(a);
}
@PutMapping (value="update/{a}")
public String update(@RequestBody Student s,@PathVariable int a) {
	return ss.update(s,a);
}
@DeleteMapping (value="Delete/{a}")
public String delete (@PathVariable int a) {
	return ss.delete(a);
}
}
