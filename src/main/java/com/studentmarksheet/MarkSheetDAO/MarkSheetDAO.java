package com.studentmarksheet.MarkSheetDAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.studentmarksheet.MarkSheetRepository.MarkSheetRepository;
import com.studentmarksheet.entity.MarkSheet.MarkSheet;

@Repository
public class MarkSheetDAO {
@Autowired
MarkSheetRepository mr;
	public String post(List<MarkSheet> m) {
          mr.saveAll(m);
		return "Registered Successfully";
	}
	public List<MarkSheet> get() {
		return mr.findAll();
	}
	public MarkSheet find(int a) {
		return mr.findById(a).get();
	}

}
