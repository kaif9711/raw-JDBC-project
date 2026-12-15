# Raw JDBC Student Management Project

A beginner-friendly Spring Boot project that demonstrates how to connect a Java application to MySQL using **raw JDBC** and perform CRUD operations on student records.

## What this project demonstrates

- Connecting Java to MySQL with JDBC
- Using `DriverManager` and `Connection`
- Using `PreparedStatement` for parameterized SQL queries
- Creating, reading, updating, and deleting student records
- Reading query results with `ResultSet`
- Mapping database rows into `Student` objects
- Handling `SQLException`
- Using try-with-resources to close JDBC resources automatically
- Running repository code with Spring Boot `CommandLineRunner`

## Technology stack

- Java 17
- Spring Boot
- Raw JDBC
- MySQL
- Maven

## Project structure

```text
src/main/java/com/example/jdbcdemo_1/
├── JdbcDemo1Application.java
├── model/
│   └── Student.java
└── repository/
    └── StudentRepository.java
```

### Main components

- `JdbcDemo1Application`: Starts Spring Boot and calls repository code with `CommandLineRunner`.
- `Student`: POJO containing `id`, `name`, `email`, and `age`.
- `StudentRepository`: Contains the raw JDBC CRUD operations.

## Database setup

Create the database and table in MySQL:

```sql
CREATE DATABASE student_db;

USE student_db;

CREATE TABLE students_1 (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(150),
    age INT
);
```

## Local configuration

Create this file locally:

```text
src/main/resources/application.properties
```

Add your own database settings:

```properties
spring.application.name=jdbcDEMO_1
spring.datasource.url=jdbc:mysql://localhost:3306/student_db
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

The file is intentionally excluded from Git because it contains database credentials.

## CRUD methods

`StudentRepository` contains these methods:

```java
createStudent(Student student)
updateStudent(Student student, Long id)
deleteStudent(Long id)
getStudentById(Long id)
getStudents()
```

The repository uses `PreparedStatement` placeholders such as `?` instead of joining values directly into SQL. This is safer and helps prevent SQL injection.

## Running the project

1. Start MySQL.
2. Create the `student_db` database and `students_1` table.
3. Create your local `application.properties` file.
4. Open the project in IntelliJ IDEA.
5. Reload Maven dependencies.
6. Run `JdbcDemo1Application`.

You can also run it with Maven:

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
./mvnw.cmd spring-boot:run
```

## Important JDBC concepts

### `executeUpdate()`

Used for `INSERT`, `UPDATE`, and `DELETE`. It returns the number of rows affected.

### `executeQuery()`

Used for `SELECT`. It returns a `ResultSet` containing the returned database rows.

### `ResultSet`

`ResultSet` provides access to the rows returned by a query. The `mapRow()` method converts each row into a `Student` object.

### Try-with-resources

The project uses try-with-resources so `Connection`, `PreparedStatement`, and `ResultSet` objects close automatically, even when an exception occurs.

## Security note

Never commit passwords, API keys, or other secrets to GitHub. Keep `application.properties` local or use environment variables and a secret-management solution for production applications.

## Learning outcome

This project builds a strong foundation in how Java applications communicate with databases at a lower level before moving to higher-level tools such as Spring Data JPA and Hibernate.

## Things Covered

- **Connect Java to MySQL using JDBC:** JDBC allows a Java application to communicate with and send SQL commands to MySQL.

- **DriverManager:** Creates a connection to the database using the URL, username, and password.

- **Connection:** Represents the active link between the Java application and MySQL.

- **PreparedStatement:** Executes parameterized SQL queries safely using `?` placeholders.

- **ResultSet:** Stores rows returned from a `SELECT` query.

- **CRUD operations:**
  - Create: `INSERT`
  - Read: `SELECT`
  - Update: `UPDATE`
  - Delete: `DELETE`

- **Map rows into Student objects:** `mapRow()` reads database columns from `ResultSet` and places them into a `Student` object.

- **Try-with-resources:** Automatically closes connections, statements, and result sets after use.

- **SQLException handling:** `try-catch` handles database errors such as invalid SQL, wrong credentials, or connection failure.

- **`application.properties`:** Stores database configuration such as URL, username, and password.

- **CommandLineRunner:** Runs repository code automatically after Spring Boot starts.
