package com.nareshit.Collections.model;

public class CustomType {
	private String empName;
	private Integer empSalary;
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public Integer getEmpSalary() {
		return empSalary;
	}
	public void setEmpSalary(Integer empSalary) {
		this.empSalary = empSalary;
	}
	public CustomType() {}
	public CustomType(String empName, Integer empSalary) {
		super();
		this.empName = empName;
		this.empSalary = empSalary;
	}
	@Override
	public String toString() {
		return "CustomType [empName=" + empName + ", empSalary=" + empSalary + "]";
	}
	
}
