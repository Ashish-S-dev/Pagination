package com.nareshit.Collections.service;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.nareshit.Collections.Dao.PersonDao;
import com.nareshit.Collections.model.Person;

@Service
public class PersonService {
	
	@Autowired
	private PersonDao personDao;
	
	public Iterable<Person> saveAllPerson(Iterable<Person> personObj){
		return personDao.saveAll(personObj);
	}
	
	public Iterable<Person> getMultiplePersonId(Iterable<Integer> personIds){
		return personDao.findAllById(personIds);
	}
	
	public Iterable<Person> findByFirstNameOrLastName(String firstName, String lastName){
		return personDao.findByFirstNameOrLastName(firstName, lastName);
	}
	
	public Person findByFirstNameAndLastName(String firstName, String lastName) {
		return personDao.findByFirstNameAndLastName(firstName, lastName);
	}
	
	public List<Person> findByLastNameOrderByCreatedDateDesc(String lastName){
		return personDao.findByLastNameOrderByCreatedDateDesc(lastName);
	}
	
	public List<Person> findByAgeLessThanEqual(Integer age){
		return personDao.findByAgeLessThanEqual(age);
	}
	
	public List<Person> findByFirstNameLike(String firstName){
		return personDao.findByFirstNameLike(firstName);
	}
	
	public List<Person> findByLastNameAndAgeLessThanEqual(String lastName, Integer age){
		return personDao.findByLastNameAndAgeLessThanEqual(lastName, age);
	
	}
	
	public List<Person> findByCreatedDateBetween(Date startDate, Date endDate){
		return personDao.findByCreatedDateBetween(startDate, endDate);
	}
	public List<Person> searchDataByLastName(String lastName){
		return personDao.searchDataByLastName(lastName);
	}
	
	public List<Person> findByLastName(String lastName, PageRequest paginationObj){
		return personDao.findByLastName(lastName, paginationObj);
	}
	
}
