package com.example.testingspring.Transactions;

import com.example.testingspring.Config.TestConfigure;
import com.example.testingspring.Entities.CheckEmbeddable;
import com.example.testingspring.Entities.Testdb;
import com.example.testingspring.Repositories.TestRepo;
import com.example.testingspring.Services.EmailService;
import org.springframework.stereotype.Service;

import java.util.Scanner;

@Service

public class TestTransaction {

   Scanner sc  = new Scanner(System.in);

   private TestRepo testRepo;
   private TestRepo testRepo2;
   private TestConfigure testConfigure;
   private EmailService emailService;

   public TestTransaction(TestRepo testRepo, TestRepo testRepo2, TestConfigure testConfigure) {
      this.testRepo = testRepo;
      this.testRepo2 = testRepo2;
      this.testConfigure = testConfigure;
   }

//   for User Adding
   public void storeuser() {

      System.out.println("Enter your username : ");
      String username = sc.nextLine();

      System.out.println("Enter your password : ");
      String password = sc.nextLine();

   System.out.println("Enter your fullname : ");
   String fullname=sc.nextLine();

      System.out.println("Enter your email : ");
   String email=sc.nextLine();


   CheckEmbeddable checkEmbeddable = CheckEmbeddable.builder()
           .fullname(fullname)
           .email(email)
           .build();

      Testdb testdb = Testdb.builder()
              .username(username)
              .password(testConfigure.passwordEncoder().encode(password))
              .checkEmbeddable(checkEmbeddable)
              .build();

        testRepo.save(testdb);



      System.out.println("user added successfully");
      System.out.println("Want to check the current user?"+testdb.getId());
   }

}
