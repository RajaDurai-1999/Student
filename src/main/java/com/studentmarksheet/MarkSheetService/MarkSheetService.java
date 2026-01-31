package com.studentmarksheet.MarkSheetService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studentmarksheet.MarkSheetDAO.MarkSheetDAO;
import com.studentmarksheet.entity.MarkSheet.MarkSheet;

@Service
public class MarkSheetService {
@Autowired
MarkSheetDAO md;
public String post(List<MarkSheet> m) {
	for(MarkSheet x:m)
	{
	int sem1Total=x.getSem1Theory()+x.getSem1Practicals();
	int sem2Total=x.getSem2Theory()+x.getSem2Practicals();
	
	x.setSem1Total(sem1Total);
	x.setSem2Total(sem2Total);
	}
	return md.post(m);
	
	
}
public List<MarkSheet> get() {
	return md.get();
}
public MarkSheet find(int a) {
	return md.find(a);
}
}
