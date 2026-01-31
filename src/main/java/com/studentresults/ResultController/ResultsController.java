package com.studentresults.ResultController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.studentresults.ResultService.ResultsService;
import com.studentresults.entity.Results;

@RestController
public class ResultsController {
@Autowired
ResultsService rs;
@PostMapping (value="PostAll")
public String postAll() {
	return rs.postAll();
}
@GetMapping (value="GetAll")
public List<Results> get(){
	return rs.get();
}
@GetMapping (value="GetTop")//Service class Implementation
public Results getTopper() {
	return rs.getTopper();
}
@GetMapping (value="GetTopperss")//Service class Implementation
public List<Results>getTopperss(){
	return rs.getToppers();
}
@GetMapping (value="GetRanges/{a}/{b}")//Service class Implementation
public List<Results> getRanges(@PathVariable int a, @PathVariable int b){
	return rs.getRange(a,b);
}


@GetMapping (value="GetToppers")//By Native Query
public List<Results>getToppers(){
	return rs.getToppers();
}
@GetMapping (value="GetRange/{a}/{b}")// By JPA Query
public List<Results> getRange(@PathVariable int a, @PathVariable int b){
	return rs.getRange(a,b);
}

}
