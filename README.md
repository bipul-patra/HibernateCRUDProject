# Hibernate CRUD Project

A Java-based Employee Management System developed using Hibernate ORM, Maven, and Oracle Database. This project demonstrates how to perform CRUD (Create, Read, Update, Delete) operations using Hibernate without writing SQL queries manually.

## Technologies Used

- **Programming Language:** Java
- **ORM Framework:** Hibernate 5.6.15
- **Build Tool:** Maven
- **Database:** Oracle Database
- **Database Connectivity:** JDBC
- **IDE:** IntelliJ IDEA

## Project Features

This application provides the following employee management operations:

1. **Add Employee** – Insert new employee details into the database.
2. **Fetch Employee by ID** – Retrieve employee details using Employee ID.
3. **View All Employees** – Display all employee records.
4. **Delete Employee** – Remove an employee record using Employee ID.
5. **Update Employee** – Modify existing employee information.

## Project Structure

```text
HibernateCRUDProject/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── hibernate/
│       │       ├── Employee.java
│       │       ├── EmployeeData.java
│       │       ├── Main.java
│       │       └── util.java
│       │
│       └── resources/
│           └── hibernate.cfg.xml
│
├── pom.xml
└── .gitignore
```

## Database Configuration

This project uses Oracle Database for storing employee information.

Update the database connection properties in `hibernate.cfg.xml` according to your local Oracle Database configuration.

Required configuration:
- Database URL
- Database Username
- Database Password
- Oracle JDBC Driver

**Note:** Replace the placeholder database password with your own credentials before running the application.

## Database Table

Hibernate automatically creates or updates the employee table using the following configuration:

```xml
<property name="hibernate.hbm2ddl.auto">update</property>
```

The employee table contains the following columns:

| Column | Data Type |
|---|---|
| employee_id | NUMBER |
| name | VARCHAR2 |
| age | NUMBER |
| salary | NUMBER |

## How to Run the Project

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Make sure Java and Maven are installed.
4. Allow Maven to download the required dependencies.
5. Configure your Oracle Database credentials in `hibernate.cfg.xml`.
6. Run `Main.java`.
7. Select an operation from the console menu.

## Learning Outcomes

- Understanding Hibernate ORM fundamentals.
- Implementing CRUD operations using Hibernate.
- Working with Hibernate Entity and Table annotations.
- Managing database sessions and transactions.
- Using Hibernate Criteria API to retrieve records.
- Integrating Java applications with Oracle Database using Maven.

---

**Developed by Bipul Patra**
