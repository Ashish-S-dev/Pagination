package com.nareshit.Collections.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nareshit.Collections.Dao.EmployeeDao;
import com.nareshit.Collections.model.CustomType;
import com.nareshit.Collections.model.Employee;

@Service
public class EmployeeService {
	@Autowired
	private EmployeeDao empDao;
	
	
	public List<Object[]> getMaxSalaryByDept(List<String> departmentNames ){
		return empDao.getMaxSalaryByDept(departmentNames);
	}
	
	public List<CustomType> giveFewColumn2(Integer empSalary){
		return empDao.giveFewColumn2(empSalary);
	}
	
	public List<Object[]> giveFewColumn(Integer empSalary){
		return empDao.giveFewColumn(empSalary);
	}
	
	public Iterable<Employee> saveEmpData(Iterable<Employee> empData) {
		return empDao.saveAll(empData);
	}
	
	public Iterable<Employee> findEmpData(){
		return empDao.findAll();
	}
	
}
