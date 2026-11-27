package hibernate;
import java.util.*;
import java.util.List;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class EmployeeData {

	public void addEmployee(Employee emp) {
		try {
			System.out.println("io");
			Configuration con = new Configuration().configure().addAnnotatedClass(Employee.class);

			SessionFactory sf = con.buildSessionFactory();

			Session session = sf.openSession();
			Transaction tx = session.beginTransaction();
			session.save(emp);
			System.out.println("successfully added to database");
			tx.commit();

		} catch (Exception e) {
			System.out.println();
		}
	}

	public void getEmployee(Integer employeeId) {
		System.out.println("getEmployee block");
		Employee employee = new Employee();
		try {
			Configuration con = new Configuration().configure().addAnnotatedClass(Employee.class);

			SessionFactory sf = con.buildSessionFactory();

			Session session = sf.openSession();
			Transaction trans = session.beginTransaction();

			employee = session.get(Employee.class, employeeId);

//			if (employee != null) {
//			    System.out.println(employee);
//			} else {
//			    System.out.println("Employee not found in DB.");
//			}
			System.out.println("EmpID: "+employee.getEmployeeId()+"Name: "+employee.getName()+"Age: "+employee.getAge()+"Salary: "+employee.getSalary());

		} catch (Exception e) {
			System.out.println("exception caught in getEmployee(int)" + e);
		}

	}

	public List<Employee> getEmployees() {
		List<Employee> employees = null;
		try {
			Configuration con = new Configuration().configure().addAnnotatedClass(Employee.class);

			SessionFactory sf = con.buildSessionFactory();

			Session session = sf.openSession();
			Transaction trans = session.beginTransaction();
			CriteriaBuilder builder = session.getCriteriaBuilder();
			CriteriaQuery<Employee> query = builder.createQuery(Employee.class);
			Root<Employee> root = query.from(Employee.class);
			query.select(root);
			Query<Employee> q = session.createQuery(query);
			employees = q.getResultList();
			employees.forEach(s -> System.out.println("EmpID: "+s.getEmployeeId()+" Name: "+ s.getName()+" Age: "+s.getAge()+ " Salary: "+s.getSalary()));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return employees;
	}

	public void deleteEmployee(Integer employeeId) {
		try {
			Configuration con = new Configuration().configure().addAnnotatedClass(Employee.class);

			SessionFactory sf = con.buildSessionFactory();

			Session session = sf.openSession();
			Transaction tx = session.beginTransaction();
			Employee emp = session.get(Employee.class, employeeId);
			if (emp != null) {
				session.delete(emp);
				tx.commit();
				System.out.println("successfully deleted");
			}

		} catch (Exception e) {
			//System.out.println(e);
		}
	}

	public void editEmployee(Employee emp) {
		try {
			Configuration con = new Configuration().configure().addAnnotatedClass(Employee.class);

			SessionFactory sf = con.buildSessionFactory();

			Session session = sf.openSession();
			Transaction tx = session.beginTransaction();
			Employee employee = session.get(Employee.class, emp.getEmployeeId());
			if (employee != null) {
				employee.setName(emp.getName());
				employee.setAge(emp.getAge());
				employee.setSalary(emp.getSalary());
				session.update(employee);
				tx.commit();
				System.out.println("Successfully edited");

			} else {
				System.out.println(" Employee not found!");
			}
		} catch (Exception e) {
			//System.out.println(e);
		}
	}
}
