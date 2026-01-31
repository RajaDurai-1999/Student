package com.studentresults.ResultDAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.studentresults.ResultRepository.ResultsRepository;
import com.studentresults.entity.Results;
@Repository
public class ResultsDAO {
@Autowired
ResultsRepository rr;
	public String postAll(List<Results> result) {
		rr.saveAll(result);
		
		return "posted successfully";
	}
	public List<Results> get() {
		
		return rr.findAll();
	}
	public List<Results> getToppers() { //Native Query
		return rr.getToppers();
	}
	public List<Results> getRange(int a, int b) {
		return rr.getRange(a,b);
	}

}
