package com.studentmarksheet.MarkSheetController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.studentmarksheet.MarkSheetService.MarkSheetService;
import com.studentmarksheet.entity.MarkSheet.MarkSheet;

@RestController
@RequestMapping (value="marks")
public class MarkSheetController {
@Autowired
MarkSheetService ms;
@PostMapping (value="PostAll")
public String post(@RequestBody List<MarkSheet>m) {
	return ms.post(m);
}
@GetMapping (value="Get")
public List<MarkSheet> get(){
	return ms.get();
}
@GetMapping (value="Find/{a}")
public MarkSheet find (@PathVariable int a) {
	return ms.find(a);
}
}
