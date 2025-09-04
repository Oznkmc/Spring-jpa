package com.example.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.entites.student;



public interface StudentRepository extends JpaRepository<student, Integer> {
    //Kendi sorgularımızı yazabiliriz.
	
	//HQL : Sınıfın ismi ve değişken isimleri kullanılarak sorgular yazılır.
	//SQL : Tablo ismi ve tablo içindeki kolon isimleri ile sorgular yazılır. SQL ile yapmak için nativeQuery=True yapmamız şart.
	  // örneğin "select * from student" gibi
	  // studen.student diyerek şemadaki tabloyu belirtmeliyiz
	// @Query(value = "FROM student",nativeQuery =false)
	// @Query(value = "select  * from student.student where first_name=?" ,nativeQuery =true)
//	List<student> findAllStudents();
	
	@Query(value = "from student s where s.id=:id")
	Optional<student> findStudentById(Integer StudentId);
	
}
