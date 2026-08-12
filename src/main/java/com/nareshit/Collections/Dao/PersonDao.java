package com.nareshit.Collections.Dao;

import java.util.Date;
import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.nareshit.Collections.model.Person;

@Repository
public interface PersonDao extends CrudRepository<Person, Integer>{
	/*
	 * 
	 * 
	 * In this section we are going to define the abstract class of Derived Method.
	 * 
	 * 
	 * 
	 */
	public Person findByFirstNameAndLastName(String firstName, String lastName);
//	select * from tbl_person where first_name = firstName and last_name = lastName
	
	public Iterable<Person> findByFirstNameOrLastName(String firstName, String lastName);
//	Select * from tbl_person where first_Name = firstName or Last_nmae = lastName
	
	public List<Person> findByLastNameOrderByCreatedDateDesc(String lastName);
	
	public List<Person> findByAgeLessThanEqual(Integer age);
	
	public List<Person> findByFirstNameLike(String firstName);
//	Select * from tbl_person where firstName like '%firstname%'
	
	public List<Person> findByLastNameAndAgeLessThanEqual(String lastName, Integer age);
//	Select * from tbl_person where last_name = lastName and age<= age
	
	public List<Person> findByCreatedDateBetween(Date startDate, Date endDate);
//	Select * from tbl_person where created_date >= startDate and created_date<= end_date;
	
	public List<Person> searchDataByLastName(String lastName);
	
	
	// Pagination Object
	
	public List<Person> findByLastName(String lastName, Pageable pageableObj);
	
}
