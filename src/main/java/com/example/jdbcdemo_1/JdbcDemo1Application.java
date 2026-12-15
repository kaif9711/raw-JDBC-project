package com.example.jdbcdemo_1;

import com.example.jdbcdemo_1.model.Student;
import com.example.jdbcdemo_1.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class JdbcDemo1Application {

    public static void main(String[] args) {
        SpringApplication.run(JdbcDemo1Application.class, args);
    }

    @Bean
    CommandLineRunner run(StudentRepository studentRepository) {
        return args -> {
            studentRepository.createStudent(new Student("akash", "akash8888@gmail.com", 22));
            // studentRepository.updateUser();
            //studentRepository.deleteUser();
            //studentRepository.getUserById();

        };
    }
}
