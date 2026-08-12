package com.nareshit.Collections.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@Entity

@Table(name="employee_tbl")

@NamedQueries( value= {
		@NamedQuery(name="Employee.getMaxSalaryByDept",
				query="select e.empDepartment, max(e.empSalary) from Employee e group by e.empDepartment having e.empDepartment in ?1"),
		
		@NamedQuery(name="Employee.giveFewColumn",
		query="select e.empName, e.empSalary from Employee e where  e.empSalary= ?1"),
		
		@NamedQuery(name="Employee.giveFewColumn2",
		query="select new com.nareshit.Collections.model.CustomType(e.empName, e.empSalary) from Employee e where  e.empSalary= ?1")
		
		}
	)

public class Employee {
	
	@Id
	@GeneratedValue(strategy= GenerationType.AUTO)
	@Column(name="emp_id")
	private Integer empId;
	
	@Column(name="emp_name")
	private String empName;
	
	@Column(name="emp_department")
	private String empDepartment;
	
	@Column(name="emp_salary")
	private Integer empSalary;

	public Integer getEmpId() {
		return empId;
	}

	public void setEmpId(Integer empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getEmpDepartment() {
		return empDepartment;
	}

	public void setEmpDepartment(String empDepartment) {
		this.empDepartment = empDepartment;
	}

	public Integer getEmpSalary() {
		return empSalary;
	}

	public void setEmpSalary(Integer empSalary) {
		this.empSalary = empSalary;
	}
	
	public Employee() {
		
	}

	public Employee(String empName, String empDepartment, Integer empSalary) {
		super();
		this.empName = empName;
		this.empDepartment = empDepartment;
		this.empSalary = empSalary;
	}

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", empDepartment=" + empDepartment + ", empSalary="
				+ empSalary + "]";
	}
	
	
}
