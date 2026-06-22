package com.example.Fullproject1;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class HelloController {

    private final MessageRepository repo;

    public HelloController(MessageRepository repo) {
        this.repo = repo;
    }


    @GetMapping("/hello")
    public String sayHello() {
        // Return first message from DB, or default if empty
        List<Message> all = repo.findAll();
        if (all.isEmpty()) {
            repo.save(new Message("Hello from Spring Boot + DB!"));
            return "Hello from Spring Boot + DB!";
        }
        return all.get(1).getText();
    }

    @GetMapping("/allhello")
    public List<Message> getAllMessages() {
        return repo.findAll(); //Fetch all records from database
    }

    @PostMapping("/hello")
    public String addMessage(@RequestBody Message msg) {
        repo.save(msg); //Message saved in MySQL database
        return "Saved: " + msg.getText();
    }
}