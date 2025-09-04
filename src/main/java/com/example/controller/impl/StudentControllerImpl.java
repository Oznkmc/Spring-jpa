package com.example.controller.impl;

import java.nio.file.Path;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.controller.IStudentController;
import com.example.dto.DtoStudent;
import com.example.dto.DtoStudentIU;
import com.example.entites.student;
import com.example.services.IStudentService;
import com.example.services.impl.StudentServiceImpl;

@RestController
@RequestMapping("/rest/api/student")
public class StudentControllerImpl implements IStudentController {
    
	@Autowired
	private StudentServiceImpl studentService;	
	
	@PostMapping(path = "/save")
	@Override
	public DtoStudent saveStudent(@RequestBody DtoStudentIU dtoStudentIU) {
		return studentService.saveStudent(dtoStudentIU);
		
	}
    
    @GetMapping(path = "/list")
	@Override
	public List<DtoStudent> getAllStudents() {
		
		return studentService.getAllStudents();
	}
	
	@Override
	@GetMapping(path = "/list/{id}")
	public DtoStudent getStudentById(@PathVariable(name = "id") Integer id)
	{
		return studentService.getStudentById(id);
	}

	@DeleteMapping(path="/delete/{id}")
	@Override
	public void deleteStudent(@PathVariable(name = "id") Integer id) {
		studentService.deleteStudent(id);
		}

	@PutMapping(path = "/update/{id}")
	@Override
	public DtoStudent updateStudent(@PathVariable(name ="id" )Integer id,@RequestBody DtoStudentIU updateStudent) {
		
		return studentService.updateStudent(id, updateStudent);
	}

	
}
