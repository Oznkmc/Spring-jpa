package com.example.services.impl;


import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.dto.DtoStudent;
import com.example.dto.DtoStudentIU;
import com.example.entites.student;

import com.example.repository.StudentRepository;
import com.example.services.IStudentService;

@Service
public class StudentServiceImpl implements IStudentService {
	List<student> studentList= new ArrayList<>();
	@Autowired
	private StudentRepository studentRepository;
	@Override
	public DtoStudent saveStudent(DtoStudentIU dtoStudentIU) {
		DtoStudent response= new DtoStudent();
		student Student=new student();
		BeanUtils.copyProperties(dtoStudentIU, Student);
		student dbstudent=studentRepository.save(Student);
		BeanUtils.copyProperties(dbstudent, response);
		return response; 
		
	}
	@Override
	public List<DtoStudent> getAllStudents() {
		List<DtoStudent> dtoList=new ArrayList<>();
	    List<student> students=studentRepository.findAll();
	    for(student Student:students)
	    {
	    	DtoStudent dto=new DtoStudent();
	    	BeanUtils.copyProperties(Student,dto);
	    	dtoList.add(dto);
	    }
		return dtoList;
		
	}

	@Override
	public DtoStudent getStudentById(Integer id) {
		DtoStudent dtoStudent=new DtoStudent();
		Optional<student> optional=studentRepository.findById(id); //id'ye göre getirebiliriz. özel fonksiyon
		if(optional.isPresent()) // içinde eleman var mı diye kontrol eder. optional list yapısına özgü
		{
		   student dbStudent =optional.get();
		   BeanUtils.copyProperties(dbStudent, dtoStudent);
		}
		return dtoStudent;
	}
	@Override
	public void deleteStudent(Integer id) {
	   DtoStudent dtoStudent=new DtoStudent();
	   Optional<student> optional=studentRepository.findById(id);
	   if(optional.isPresent())
	   {
		   studentRepository.delete(optional.get());
	   }
		
		
		}
	@Override
	public DtoStudent updateStudent(Integer id, DtoStudentIU dtoStudentIU) {
		DtoStudent dtoStudent=new DtoStudent();
		Optional<student> optional=studentRepository.findStudentById(1);
		if(optional.isPresent())
		{
			student dbStudent=optional.get();
			dbStudent.setFirstName(dtoStudentIU.getFirstName());
			dbStudent.setLastName(dtoStudentIU.getLastName());
			dbStudent.setBirthOfDate(dtoStudentIU.getBirthOfDate());
			student uptatedStudent=studentRepository.save(dbStudent);
			BeanUtils.copyProperties(uptatedStudent,dtoStudent);
			return dtoStudent;
		}
		return null;
	}

}
