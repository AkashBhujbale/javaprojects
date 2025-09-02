package com.akash.employee_salary_management;

public class Employee
{
protected int id;
protected String name;
public Employee(int id, String name) {
	super();
	this.id = id;
	this.name = name;
}
public double calculateSalary()
{
return 0.0;	
}
}
class FullTimeEmployee extends Employee
{
protected double salary;

public FullTimeEmployee(int id, String name, double salary) {
	super(id, name);
	if(salary<=0) {
		System.err.println("Enter positive Salary!!!!");
		System.exit(0);
	}
	this.salary = salary;
}
public double calculateSalary() 
{
	return salary;
}
}
class PartTimeEmployee  extends Employee
{
protected double hourlyRate;
protected int hoursWorked;
public PartTimeEmployee(int id, String name, double hourlyRate, int hoursWorked) {
	super(id, name);
	if(hourlyRate<=0 || hoursWorked<=0 ) {
		System.err.println("Enter positive inputs!!!!");
		System.exit(0);
	}
	this.hourlyRate = hourlyRate;
	this.hoursWorked = hoursWorked;
}
public double calculateSalary() 
{
	return hourlyRate*hoursWorked;
}
} 
