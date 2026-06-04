package org.snad.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Department {
	@Id
	@Column(name="deptint")
private int deptId;
private String deptName;
@OneToMany(mappedBy="department",cascade=CascadeType.ALL)
 private List<Employee>employee;
 public Department() {
	 
 }
 public Department(int deptId, String deptName, List<Employee> employee) {
	super();
	this.deptId = deptId;
	this.deptName = deptName;
	this.employee = employee;
 }
 public int getDepId() {
	return deptId;
 }
 public void setDepId(int depId) {
	this.deptId = depId;
 }
 public String getDeptName() {
	return deptName;
 }
 public void setDeptName(String deptName) {
	this.deptName = deptName;
 }
 public List<Employee> getEmployee() {
	return employee;
 }
 public void setEmployee(List<Employee> employee) {
	this.employee = employee;
 }
 

}
