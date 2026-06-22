package com.example.Logindb;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@CrossOrigin(origins = "*")
public class LoginController {
    private final LoginRepository repo;

    public LoginController(LoginRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginModel model) {
        // 1. Grab all rows from your PostgreSQL table
        List<LoginModel> allUsers = repo.findAll();

        // 2. Look through the list to find a user with the matching username
        LoginModel foundUser = null;
        for (LoginModel user : allUsers) {
            if (user.getUsername().equals(model.getUsername())) {
                foundUser = user;
                break; // Stop looking once we find the username
            }
        }

        // 3. Evaluate the 3 specific conditions
        if (foundUser == null) {
            // Condition A: Username does not exist at all
            return "invalid credentials";
        } else if (!foundUser.getPassword().equals(model.getPassword())) {
            // Condition B: Username exists, but the password is wrong
            return "incorrect password";
        } else {
            // Condition C: Both username and password match perfectly
            return "Login successful";
        }
    }

}