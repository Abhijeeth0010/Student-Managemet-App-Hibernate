package com.kodnest.hibernate4.Student_Management_System;

import java.util.Objects;
import java.util.Scanner;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "student_table")
public class Student {
	
	@Id
	int Student_Id;
	
	@Column
	String Student_Name;
	
	@Column
	int Student_Age;
	
	@Column
	String Roll_No;

	@Column
	String Password;

	public int getStudent_Id() {
		return Student_Id;
	}

	public void setStudent_Id(int student_Id) {
		Student_Id = student_Id;
	}

	public String getStudent_Name() {
		return Student_Name;
	}

	public void setStudent_Name(String student_Name) {
		Student_Name = student_Name;
	}

	public int getStudent_Age() {
		return Student_Age;
	}

	public void setStudent_Age(int student_Age) {
		Student_Age = student_Age;
	}

	public String getRoll_No() {
		return Roll_No;
	}

	public void setRoll_No(String roll_No) {
		Roll_No = roll_No;
	}

	public String getPassword() {
		return Password;
	}

	public void setPassword(String password) {
		Password = password;
	}

	
	
	@Override
	public int hashCode() {
		return Objects.hash(Password, Roll_No, Student_Age, Student_Id, Student_Name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return Objects.equals(Password, other.Password) && Objects.equals(Roll_No, other.Roll_No)
				&& Student_Age == other.Student_Age && Student_Id == other.Student_Id
				&& Objects.equals(Student_Name, other.Student_Name);
	}

	@Override
	public String toString() {
		return "Student [Student_Id=" + Student_Id + ", Student_Name=" + Student_Name + ", Student_Age=" + Student_Age
				+ ", Roll_No=" + Roll_No + ", Password=" + Password + "]";
	}

	public Student(int student_Id, String student_Name, int student_Age, String roll_No, String password) {
		super();
		Student_Id = student_Id;
		Student_Name = student_Name;
		Student_Age = student_Age;
		Roll_No = roll_No;
		Password = password;
	}
	
	
	public Student() {
		super();
	}
}
	