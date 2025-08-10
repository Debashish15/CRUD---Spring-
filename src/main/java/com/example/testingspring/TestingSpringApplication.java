package com.example.testingspring;

import com.example.testingspring.Controller.TestController;
import com.example.testingspring.Entities.CheckEmbeddable;
import com.example.testingspring.Entities.Testdb;
import com.example.testingspring.Repositories.TestRepo;
import com.example.testingspring.Transactions.TestTransaction;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class TestingSpringApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(TestingSpringApplication.class, args);


    }
}
