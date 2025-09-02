package com.akash.employee_salary_management;
import java.util.Scanner;

public class EmployeeSalary {

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
	System.out.println("***Salary Calculation");
	System.out.println("Menu***");
	System.out.println("Please select the Employee type");
	System.out.println(" 1) FullTime Employees  ");
	System.out.println("2) PartTime Employees  ");
	System.out.println("Enter Employee Type ");
	int option = sc.nextInt();
	if(option==1) 
	{
	
	System.out.println("Enter Fulltime Employee Id :");
	int id=sc.nextInt();
	System.out.println("Enter Fulltime Employee Name:");
	String name=sc.next();
	System.out.println("Enter Fulltime Employee salary :");
	double salary=sc.nextDouble();
	
	var e =new FullTimeEmployee(id,name,salary);
	System.out.println( name+" salary is:"+ e.calculateSalary());
	
	}
	else if(option==2) {
		System.out.println("Enter Fulltime Employee Id :");
		int id=sc.nextInt();
		System.out.println("Enter Fulltime Employee Name:");
		String name=sc.next();
		System.out.println("Enter  Employee hourlyRate:");
		double hourlyRate=sc.nextDouble(); 
		System.out.println("Enter Employee hoursWorked:");
		int hoursWorked=sc.nextInt();
		
		var e =new PartTimeEmployee(id,name,hourlyRate,hoursWorked);
		System.out.println( name+" salary is:"+ e.calculateSalary());
	}
	
	

	}

}
