package com.example.demo.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedStoredProcedureQuery;

@Entity

public class book3 {

	@Id
	private String eeid;
	private String fullname;
	private String department;
	private String businessUnit;
	private String Gender;
	private String ethnicity;
	private int age;
	private String hireDate;
	private int salary;
	private double bonus;
	private String country;
	private String city;
	private String exitdate;
    
	public String getEeid() {
		return eeid;
	}

	public void setEeid(String eeid) {
		this.eeid = eeid;
	}

	public String getFullname() {
		return fullname;
	}

	public void setFullname(String fullname) {
		this.fullname = fullname;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getBusinessUnit() {
		return businessUnit;
	}

	public void setBusinessUnit(String businessUnit) {
		this.businessUnit = businessUnit;
	}

	public String getGender() {
		return Gender;
	}

	public void setGender(String gender) {
		Gender = gender;
	}

	public String getEthnicity() {
		return ethnicity;
	}

	public void setEthnicity(String ethnicity) {
		this.ethnicity = ethnicity;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getHireDate() {
		return hireDate;
	}

	public void setHireDate(String hireDate) {
		this.hireDate = hireDate;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public double getBonus() {
		return bonus;
	}

	public void setBonus(double bonus) {
		this.bonus = bonus;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getExitdate() {
		return exitdate;
	}

	public void setExitdate(String exitdate) {
		this.exitdate = exitdate;
	}

	@Override
	public String toString() {
		return "book3 [eeid=" + eeid + ", fullname=" + fullname + ", department=" + department + ", businessUnit="
				+ businessUnit + ", Gender=" + Gender + ", ethnicity=" + ethnicity + ", age=" + age + ", hireDate="
				+ hireDate + ", salary=" + salary + ", bonus=" + bonus + ", country=" + country + ", city=" + city
				+ ", exitdate=" + exitdate + "]";
	}

}
