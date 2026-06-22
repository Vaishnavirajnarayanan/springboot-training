package com.example.Logindb;
import jakarta.persistence.*;
@Entity
@Table(name = "users")
public class LoginModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String password;

    // Default Constructor (Required by JPA)
    public LoginModel() {}

    // Constructor to easily add users later
    public LoginModel(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
}
