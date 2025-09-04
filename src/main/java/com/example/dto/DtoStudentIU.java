package com.example.dto;

import java.util.Date;


import jakarta.validation.constraints.NotEmpty;


import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DtoStudentIU {

	
	private String firstName;
	
	private String lastName;
	
	
	private Date birthOfDate;
}
