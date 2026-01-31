package com.studentmarksheet.MarkSheetRepository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.studentmarksheet.entity.MarkSheet.MarkSheet;

public interface MarkSheetRepository extends JpaRepository<MarkSheet, Integer>{

	

}
