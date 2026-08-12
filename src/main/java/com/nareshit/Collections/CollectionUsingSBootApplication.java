package com.nareshit.Collections;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort.Direction;

import com.nareshit.Collections.model.CustomType;
import com.nareshit.Collections.model.Employee;
import com.nareshit.Collections.model.Person;
import com.nareshit.Collections.service.EmployeeService;
import com.nareshit.Collections.service.PersonService;

@SpringBootApplication
public class CollectionUsingSBootApplication implements CommandLineRunner{

	@Autowired
	private PersonService personService;
	@Autowired
	private EmployeeService empService;
	
	public static void main(String[] args) {
		SpringApplication.run(CollectionUsingSBootApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
//		createPerson();
//		searchPerson();
		
//		findByFirstNameAndLastName();
//		findByFirstNameOrLastName();
		
		
//		findByLastNameOrderByCreatedDateDesc();
//		findByAgeLessThanEqual();
		
//		findByFirstNameLike();
//		findByLastNameAndAgeLessThanEqual();
		
//		findByCreatedDateBetween();
		
		
           //		Named Query
//		searchDataByLastName();
		
		// Emp Data
//		createEmpData();
//		getMaxSalaryByDept();
//		giveFewColumn2();
		findByLastName();
		
		
	}
	
	
	// Pagination Code
	public void findByLastName() {
		
		System.out.println("First Page ----------------------");
		Iterable<Person> list = personService.findByLastName("kumar", PageRequest.of(0, 3,Direction.DESC,"firstName"));
		for(Person person : list) {
			System.out.println(person);
		}
		
	}
	
	
	private void giveFewColumn2() {
		Iterable<CustomType>list = empService.giveFewColumn2(300000);
		for(CustomType person : list) {
			System.out.println("Person Object"+ person.toString());
		}
	}
	
	private void giveFewColumn() {
		List<Object[]> list = empService.giveFewColumn(300000);
		list.forEach(arr->{
			System.out.println(Arrays.toString(arr));
		});
	}
	
	private void getMaxSalaryByDept() {
		List<Object[]> list = empService.getMaxSalaryByDept(Arrays.asList("Admin", "IT", "HR"));
		list.forEach(arr->{
			System.out.println(Arrays.toString(arr));
		});
	}
	
	
	public void createEmpData() {
		List<Employee> empList = Arrays.asList(
				new Employee("Aman", "IT", 100000),
				new Employee("Akansha", "IT", 200000),
				new Employee("Arman", "Admin", 300000),
				new Employee("Ashish", "Admin", 300000),
				new Employee("Durgesh", "HR", 300000),
				new Employee("Dogesh", "HR", 20000),
				new Employee("Amit", "sales", 10000),
				new Employee("Anshik", "sales", 90000)
				);
		
		Iterable<Employee> list = empService.saveEmpData(empList);
		for( Employee emp : list) {
			System.out.println("Employee Object "+emp.toString());
		}
	}
	
	
	public void createPerson() {
		List<Person> personList = Arrays.asList(
				new Person("Aman1","Kumar","am@gmail.com", 20),
				new Person("Aman2","Kumar","am@gmail.com", 20),
				new Person("Aman3","Kumar","am@gmail.com", 20),
				new Person("Aman4","Kumar","am@gmail.com", 20),
				new Person("Aman5","Kumar","am@gmail.com", 20),
				new Person("Aman6","Kumar","am@gmail.com", 20),
				new Person("Aman7","Kumar","am@gmail.com", 20)
				);
		Iterable<Person>list = personService.saveAllPerson(personList);
		for(Person person : list) {
			System.out.println("Person Object"+ person.toString());
		}
		
	}
	public void searchPerson() {
		List<Integer> personList = new ArrayList<>();
		
		personList.add(1);
		personList.add(2);
		personList.add(3);
		personList.add(4);
		personList.add(5);
		personList.add(10);
		personList.add(20);
		
		personList.add(34);
		personList.add(5);
		personList.add(6);
		
		personList.add(7);
		
		Iterable<Person> personsList = personService.getMultiplePersonId(personList);
		for(Person person:personsList) {
			System.out.println("Person Object"+person.toString());
		}
		
	} 
	
	private void findByFirstNameOrLastName() {
		Iterable<Person> personList = personService.findByFirstNameOrLastName("Aman2", "Kumar");
		for(Person personObj: personList) {
			System.out.println("Person Object OR Res : " + personObj);
		}
		
	}
	
	private void searchDataByLastName() {
		Iterable<Person> personList = personService.searchDataByLastName("Kumar");
		for(Person personObj: personList) {
			System.out.println("Search Data According to LastName namedQuery "+personObj.toString());
		}
	}
	
	private void findByFirstNameAndLastName() {
		Person personObj = personService.findByFirstNameAndLastName("Aman2", "Kumar");
		System.out.println("Person And Result : "+personObj.toString());
	}
	
	private void findByLastNameOrderByCreatedDateDesc() {
		Iterable<Person> personList = personService.findByLastNameOrderByCreatedDateDesc("Kumar");
		for(Person personObj: personList) {
			System.out.println("Created Date Sorting "+personObj.toString());
		}
	}
	
	private void findByAgeLessThanEqual() {
		Iterable<Person> personList = personService.findByAgeLessThanEqual(21);
		for(Person personObj: personList) {
			System.out.println("Person Age Less Less than 21"+personObj.toString());
		}
	}
	
	private void findByFirstNameLike(){
		Iterable<Person> personList = personService.findByFirstNameLike("%am%");
		for(Person personObj:personList ) {
			System.out.println("Person List : "+ personObj.toString());
		}
	}
	
	private void findByLastNameAndAgeLessThanEqual() {
		Iterable<Person> personList = personService.findByLastNameAndAgeLessThanEqual("Kumar",10);
		for(Person personObj:personList ) {
			System.out.println("Person List : "+ personObj.toString());
		}
	}
	
	private void findByCreatedDateBetween() {
		Iterable<Person> personList =  personService.findByCreatedDateBetween(getDateWithString("2026-01-21 00:11:55"), getDateWithString("2026-01-21 00:12:10"));
		for( Person personObj : personList) {
			System.out.println("Date Base Searching : "+personObj);
		}
	}
	private Date getDateWithString(String date) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		try {
			return sdf.parse(date);
		}catch(ParseException pe) {
			throw new RuntimeException(pe);
		}
	}
	
}
