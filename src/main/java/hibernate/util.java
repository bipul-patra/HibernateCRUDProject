package hibernate;

import java.util.Scanner;

public class util {

	Scanner sc= new Scanner(System.in);

    EmployeeData empData = new EmployeeData();
    Employee emp = new Employee();

    public void fetchEmp() {
    	System.out.println("enter the employee ID to fetch");
    	int n=sc.nextInt();
    	empData.getEmployee(n);
    }

    public void addEmp() {
    	System.out.println("enter the employeeID");
    	int id=sc.nextInt();
    	System.out.println("enter the employee NAME");
    	String name=sc.next();
    	System.out.println("enter the employee AGE");
    	int age=sc.nextInt();
    	System.out.println("enter the employee SALARY");
    	int sal=sc.nextInt();
    	emp.setEmployeeId(id);
    	emp.setName(name);
    	emp.setAge(age);
    	emp.setSalary(sal);
    	empData.addEmployee(emp);
    }

    public void getEmps() {
    	empData.getEmployees();
    }

    public void delEmp() {
    	System.out.println("enter the employee ID to delete");
    	int n=sc.nextInt();
    	empData.deleteEmployee(n);
    }

    public void editEmp() {
    	System.out.println("enter the employeeID");
    	int id=sc.nextInt();
    	System.out.println("enter the employee NAME");
    	String name=sc.next();
    	System.out.println("enter the employee AGE");
    	int age=sc.nextInt();
    	System.out.println("enter the employee SALARY");
    	int sal=sc.nextInt();
    	emp.setEmployeeId(id);
    	emp.setName(name);
    	emp.setAge(age);
    	emp.setSalary(sal);
    	empData.editEmployee(emp);
    }



}
