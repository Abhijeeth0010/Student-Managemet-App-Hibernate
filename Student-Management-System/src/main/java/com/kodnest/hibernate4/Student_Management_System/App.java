package com.kodnest.hibernate4.Student_Management_System;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

/**
 * Hello world!
 *
 */
public class App 
{
	static Scanner sc = new Scanner(System.in);

	static SessionFactory sessionFactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

	public static void main( String[] args )
	{  
		while(true) {
			System.out.println("Enter 1 to Add Student.");
			System.out.println("Enter 2 to Update Student.");
			System.out.println("Enter 3 to Get Student.");
			System.out.println("Enter 4 to Delete Student.");
			System.out.println("Enter 5 to view All Students.");
			System.out.println("Other Key to Exit");

			int choice = sc.nextInt();
			switch (choice) {
			case 1 : addStudent();
			break;
			case 2 : updateStudent();
			break;
			case 3 : getStudent();
			break;
			case 4 : deleteStudent(); 
			break;
			case 5: viewAllStudents();
			break;
			default : System.out.println("Thank you for using.. ");
					sessionFactory.close();
					return;
			}
		}
	}

	public static void addStudent() {
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter the id, name, age, rollno, password");
		Student student = new Student();
		student.setStudent_Id(sc.nextInt());
		student.setStudent_Name(sc.next());
		student.setStudent_Age(sc.nextInt());
		student.setRoll_No(sc.next());
		student.setPassword(sc.next());
		session.persist(student);
		transaction.commit();
		session.close();
		System.out.println("Employee Added sucessfully");
	}

	public static void deleteStudent() {
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter Student id to delete the student: ");
		int id = sc.nextInt();
		Student student = session.get(Student.class, id);
		if (student != null) {
			session.remove(student);
			System.out.println("Student with Id " + id + " deleted sucessfully.");
		} else {
			System.out.println("Student with Id " + id + " does not exist.");
		}
		transaction.commit();
		session.close();	
	}

	public static void updateStudent() {
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter Student id to update the student data.");
		int id = sc.nextInt();
		Student student = session.get(Student.class, id);
		if (student != null) {
			System.out.println("Enter the column to update");
			System.out.println("Enter n -> to update name.");
			System.out.println("Enter a -> to update age.");
			System.out.println("Enter r -> to update roll_no.");
			System.out.println("Enter p -> to update password.");
			System.out.println("Enter other keys to go back.");

			int choice = sc.next().charAt(0);
			switch (choice) {

			case 'n' : 
				System.out.println("Enter name to update:");	
				student.setStudent_Name(sc.next());
				session.persist(student);
				transaction.commit();
				System.out.println("Name updated Sucessfully.");
				break;

			case 'a' : 
				System.out.println("Enter Age to update:");	
				student.setStudent_Age(sc.nextInt());
				session.persist(student);
				transaction.commit();
				System.out.println("Age updated Sucessfully.");
				break;

			case 'r' : 
				System.out.println("Enter Roll_No to update:");
				student.setRoll_No(sc.next());
				session.persist(student);
				transaction.commit();
				System.out.println("Roll_No updated Sucessfully.");
				break;

			case 'p' : 
				System.out.println("Enter Password to update:");
				student.setPassword(sc.next()); 
				session.persist(student);
				transaction.commit();
				System.out.println("Password updated Sucessfully.");
				break;
			default : System.out.println("Invalid Input");
			return;
			}
		} else {
			System.out.println("Student with Id " + id + " does not exist.");
		}
		session.close();

	}
	
	public static void getStudent() {
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter Student id to get the student: ");
		int id = sc.nextInt();
		Student student = session.get(Student.class, id);
		if (student != null) {
			System.out.println(student);
		} else {
			System.out.println("Student with id " + id + " does not exist.");
		}
		transaction.commit();
		session.close();
	}

	public static void viewAllStudents() {
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		
		String hql = "FROM Student";
	
		Query<Student> query = session.createQuery(hql, Student.class);
		
		List<Student> students = query.list();
	
		if (!students.isEmpty()) {
			System.out.println("All Students:");
			for (Student student : students) {
				System.out.println("Id: " + student.getStudent_Id() + ", Name: " + student.getStudent_Name() + ", Age: " + student.getStudent_Age() + ", Roll No: "  + student.getRoll_No() + ", Password: " + student.getPassword());
			}
		} else {
			System.out.println("No Students in Table.");
		}
		
		transaction.commit();
		session.close();
		
	}
}
