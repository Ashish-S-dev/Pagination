package com.nareshit.Collections.Dao;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.nareshit.Collections.model.CustomType;
import com.nareshit.Collections.model.Employee;

@Repository
public interface EmployeeDao extends CrudRepository<Employee, Integer> {
	
	
	public List<Object[]> getMaxSalaryByDept( List<String> dept_names);
	
	
	public List<Object[]> giveFewColumn(Integer empSalary);
	public List<CustomType> giveFewColumn2(Integer empSalary);
	
	
}
