package com.studentresults.ResultRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.studentresults.entity.Results;


public interface ResultsRepository extends JpaRepository<Results, Integer>{

	
	@Query (value="select* from results  order by total_marks desc limit 3",nativeQuery = true)
	List<Results> getToppers();
	
	
	@Query (value="select r from Results r where r.totalMarks between :a and :b") //JPA Query
	public List<Results> getRange(@Param("a")int a, @Param("b")int b);
}
