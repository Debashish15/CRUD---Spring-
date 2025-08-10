package com.example.testingspring.Controller;

import com.example.testingspring.Entities.CheckEmbeddable;
import com.example.testingspring.Entities.Testdb;
import com.example.testingspring.Repositories.TestRepo;
import com.example.testingspring.Services.EmailService;
import com.example.testingspring.Transactions.TestTransaction;
import org.springframework.cache.annotation.Cacheable;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@AllArgsConstructor
@RestController
public class TestController {

    EmailService emailService;
    TestRepo testRepo;
    TestTransaction testTransaction;


//    for access the particular use acess
    @Cacheable("user")
    @GetMapping("/User/{id}")
    public Optional<Testdb> getUserById(@PathVariable Long id) {

       if (testRepo.existsById(id)) {
           String x ="debashishpahan245@gmail.com";
           String y = "Congratulations, you are logged in";
           String z = "Dear " + x + ",\n\n"
                   + "user fetched Succefully -  use postman to see the Details . \n\n"
                   + "If you have any questions or need further assistance, feel free to reach out to us.\n\n"
                   + "Best regards,\n"
                   + "Debashish Pahan";

           emailService.sendEmail(x,y,z);

           return testRepo.findById(id);
       }

       else {
           String x ="debashishpahan245@gmail.com";
           String y = "Oops, you are logged out";
           String z = "Dear " + x + ",\n\n"
                   + "user not found! - kindly , try Again! \n\n"
                   + "If you have any questions or need further assistance, feel free to reach out to us.\n\n"
                   + "Best regards,\n"
                   + "Debashish Pahan";

           emailService.sendEmail(x,y,z);
       }
       return Optional.empty();
    }


//    for accss all user
    @Cacheable("Alluser")
    @GetMapping("/AllUser")
    public Iterable<Testdb> getAllUsers() {

        String x ="debashishpahan245@gmail.com";
        String y = "Congratulations, you are logged in! - Alluser found successfully";
        String z = "Dear " + x + ",\n\n"
                + "All user Details fetched Successfully - use Postman to see the Details\n\n"
                + "If you have any questions or need further assistance, feel free to reach out to us.\n\n"
                + "Best regards,\n"
                + "Debashish";

        emailService.sendEmail(x,y,z);

        return testRepo.findAll();
    }

//    for delete a particular user
    @GetMapping("/Delete/{id}")
  public String deleteUserById(@PathVariable Long id) {

        if (testRepo.existsById(id)) {

            String x ="debashishpahan245@gmail.com";
            String y = "Congratulations, you are logged in! - user delete successfully";
            String z = "Dear " + x + ",\n\n"
                    + "User Deleted Successfully  - use Postman to see the Details\n\n"
                    + "If you have any questions or need further assistance, feel free to reach out to us.\n\n"
                    + "Best regards,\n"
                    + "Debashish";

            emailService.sendEmail(x,y,z);

        testRepo.deleteById(id);
       return "User Deleted Successfully";
   }
   else {
            String x ="debashishpahan245@gmail.com";
            String y = "Oops, you are logged out";
            String z = "Dear " + x + ",\n\n"
                    + "user not found! - kindly , try Again for Delete User ! \n\n"
                    + "If you have any questions or need further assistance, feel free to reach out to us.\n\n"
                    + "Best regards,\n"
                    + "Debashish Pahan";

            emailService.sendEmail(x,y,z);
       return "User Not Found";
   }
  }

//  delete all user
  @GetMapping("/DeleteAll")
  public String deleteAllUsers() {

      String x ="debashishpahan245@gmail.com";
      String y = "Congratulations, you are logged in! - Alluser delete successfully";
      String z = "Dear " + x + ",\n\n"
              + "AllUser Deleted Successfully  - use Postman to see the Details\n\n"
              + "If you have any questions or need further assistance, feel free to reach out to us.\n\n"
              + "Best regards,\n"
              + "Debashish";

      emailService.sendEmail(x,y,z);

        testRepo.deleteAll();
        return "AllUser Deleted Successfully";
  }

  @GetMapping("/AddUser")
    public String addUser() {

        if (true) {
            testTransaction.storeuser();

            String x = "debashishpahan245@gmail.com";
            String y = "Congratulations, you are logged in!  - User added successfully";
            String z = "Dear " + x + ",\n\n"
                    + "User Saved Successfully  - use Postman to see the Details\n\n"
                    + "If you have any questions or need further assistance, feel free to reach out to us.\n\n"
                    + "Best regards,\n"
                    + "Debashish";

            emailService.sendEmail(x, y, z);

            return "User Added Successfully";
        }
            return "user not added";
  }

//  User Update By Id
  @PostMapping("/UserUpdate/{id}")
    public String updateUserById(@PathVariable Long id,
                                 @RequestParam String NewEmail,
                                 @RequestParam String NewName,
                                 @RequestParam String NewPassword,
                                 @RequestParam String NewUserName) {
        var val = testRepo.findById(id);

        if (val.isPresent()) {
            Testdb test = val.get();
            test.setUsername(NewUserName);
            test.setPassword(NewPassword);
            test.getCheckEmbeddable().setEmail(NewEmail);
            test.getCheckEmbeddable().setFullname(NewName);
            testRepo.save(test);

            String x =NewEmail;
            String y = "Congratulations, you are logged in! - User Update successfully";
            String z = "Dear User "+ ",\n\n"
                    + "Full Name : " +test.getCheckEmbeddable().getFullname()+"\n\n"
                    +"Email : "+test.getCheckEmbeddable().getEmail()+"\n\n"
                    +"UserName : "+test.getUsername()+"\n\n"
                    + "Your Data has been Updated Successfully - use Postman to see the Details\n\n"
                    + "If you have any questions or need further assistance, feel free to reach out to us.\n\n"
                    + "Best regards,\n"
                    + "Debashish";

            emailService.sendEmail(x,y,z);

            return "User Updated Successfully";
        }
      String x ="debashishpahan245@gmail.com";
      String y = "Oops, you are logged out";
      String z = "Dear " + x + ",\n\n"
              + "user not found & Update! - kindly , try Again! \n\n"
              + "If you have any questions or need further assistance, feel free to reach out to us.\n\n"
              + "Best regards,\n"
              + "Debashish Pahan";

      emailService.sendEmail(x,y,z);

       return "user not updated";
  }
}
