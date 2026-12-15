package com.example.jdbcdemo_1.repository;

import com.example.jdbcdemo_1.model.Student;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
// Repository class responsible for communicating with the students_1 table.
public class StudentRepository {

    // Spring injects these values from application.properties.
    // DriverManager uses them to establish a MySQL connection.
    @Value("${spring.datasource.url}")
    private String url;

    @Value("${spring.datasource.username}")
    private String username;

    @Value("${spring.datasource.password}")
    private String password;

    /**
     * Inserts a new student into the students_1 table.
     *
     * @param student object containing the name, email, and age to insert
     */
    public void createStudent(Student student) {
        // The ? symbols are placeholders. Values are supplied below by the PreparedStatement.
        String query = "INSERT INTO students_1 (name, email, age) VALUES (?, ?, ?)";

        // try-with-resources closes both resources automatically, even if an exception occurs.
        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            // Set values in the same order as the placeholders in the SQL query.
            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setInt(3, student.getAge());

            // executeUpdate() is used for INSERT, UPDATE, and DELETE queries.
            int rowsAffected = preparedStatement.executeUpdate();
            System.out.println(rowsAffected == 1
                    ? "Student created successfully"
                    : "Student creation failed");

        } catch (SQLException e) {
            System.out.println("Database operation failed");
            e.printStackTrace();
        }
    }

    /**
     * Updates the name, email, and age of an existing student.
     *
     * @param student object containing the new values
     * @param id ID of the student that should be updated
     */
    public void updateStudent(Student student, Long id) {
        String query = "UPDATE students_1 SET name = ?, email = ?, age = ? WHERE id = ?";

        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setInt(3, student.getAge());
            preparedStatement.setLong(4, id);

            // The returned value is the number of rows changed by the query.
            int rowsAffected = preparedStatement.executeUpdate();
            System.out.println(rowsAffected == 1
                    ? "Student updated successfully"
                    : "Student not found");

        } catch (SQLException e) {
            System.out.println("Database operation failed");
            e.printStackTrace();
        }
    }

    /**
     * Deletes one student from the table.
     *
     * @param id ID of the student to delete
     */
    public void deleteStudent(Long id) {
        String query = "DELETE FROM students_1 WHERE id = ?";

        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setLong(1, id);

            int rowsAffected = preparedStatement.executeUpdate();
            System.out.println(rowsAffected == 1
                    ? "Student deleted successfully"
                    : "Student not found");

        } catch (SQLException e) {
            System.out.println("Database operation failed");
            e.printStackTrace();
        }
    }

    /**
     * Finds one student by ID and converts the database row into a Student object.
     *
     * @param id ID of the student to find
     * @return the matching Student, or null when no student is found
     */
    public Student getStudentById(Long id) {
        String query = "SELECT id, name, email, age FROM students_1 WHERE id = ?";

        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setLong(1, id);

            // executeQuery() is used for SELECT statements.
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                // next() moves to the first row returned by the database.
                if (resultSet.next()) {
                    return mapRow(resultSet);
                }
            }

        } catch (SQLException e) {
            System.out.println("Database operation failed");
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Retrieves every student from the students_1 table.
     *
     * @return a list of all students; the list is empty when no rows exist
     */
    public List<Student> getStudents() {
        String query = "SELECT id, name, email, age FROM students_1";
        List<Student> students = new ArrayList<>();

        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            // Continue until all rows have been read.
            while (resultSet.next()) {
                students.add(mapRow(resultSet));
            }

        } catch (SQLException e) {
            System.out.println("Database operation failed");
            e.printStackTrace();
        }

        return students;
    }

    // Copies the values from the current ResultSet row into a Student object.
    private Student mapRow(ResultSet resultSet) throws SQLException {
        Student student = new Student();
        student.setId(resultSet.getLong("id"));
        student.setName(resultSet.getString("name"));
        student.setEmail(resultSet.getString("email"));
        student.setAge(resultSet.getInt("age"));
        return student;
    }
}
