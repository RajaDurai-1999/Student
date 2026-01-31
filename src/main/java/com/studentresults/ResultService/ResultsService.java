package com.studentresults.ResultService;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.studentresults.ResultDAO.ResultsDAO;
import com.studentresults.ResultRepository.ResultsRepository;
import com.studentresults.entity.Results;

import pojo.MarkSheetPojo;
import pojo.StudentPojo;

@Service
public class ResultsService {
@Autowired
RestTemplate rt;
@Autowired
ResultsDAO rd;
@Autowired
ResultsRepository rr;
	public String postAll() {
		String url="http://localhost:8090/GetAll";
		String url1="http://localhost:8091/marks/Get";
		ResponseEntity<List<StudentPojo>>x=rt.exchange(url,HttpMethod.GET,null,new ParameterizedTypeReference<List<StudentPojo>> () {});
		List<StudentPojo>a=x.getBody();
		ResponseEntity<List<MarkSheetPojo>>y=rt.exchange(url1,HttpMethod.GET,null,new ParameterizedTypeReference<List<MarkSheetPojo>> () {});
		List<MarkSheetPojo>b=y.getBody();
		
		List<Results> result = new ArrayList<>();
		for (int i = 0; i < a.size() ;i++) {

			Results r1= new Results();
			for (int j = 0; j < b.size(); j++) {
				
				if(a.get(i).getRollNumber() ==b.get(j).getRollNumber())
				{
					r1.setName(a.get(i).getName());
					r1.setRollNumber(a.get(i).getRollNumber());
					r1.setTotalMarks((b.get(j).getSem1Total()+b.get(j).getSem2Total())/2);			
					if(a.get(i).getAttendance()>=90 && r1.getTotalMarks()<=95)
					{
					r1.setTotalMarks(r1.getTotalMarks()+5);
				    }
					r1.setPercentage(r1.getTotalMarks());
			      
				}
				
			}
			
			  result.add(r1);
				
		}
		
		return rd.postAll(result);

		
	}
	public List<Results> get() {
		return rd.get();
	}
	public Results getTopper() {//Service Clas Implementation
		List<Results>a=rr.findAll();
		Results x=a.stream().max(Comparator.comparing(Results::getTotalMarks)).get();
		return x;
	}
	public List<Results> getTopperss(){
		List<Results>b=rr.findAll();
		List<Results> y=b.stream().sorted(Comparator.comparing(Results::getTotalMarks).reversed()).limit(3).collect(Collectors.toList());
		return y;
	}
	public List<Results> getRanges(int a,int b) {
		List<Results>c=rr.findAll();
		List<Results> z=c.stream().filter(x->(x.getTotalMarks()>=a && x.getTotalMarks()>=b)).collect(Collectors.toList());
		return z;
	}
	
	
	public List<Results> getToppers() { // Native Query
		
		return rd.getToppers();
	}
	public List<Results> getRange(int a, int b) { //jpa Query
		return rd.getRange(a,b);
	}


}
