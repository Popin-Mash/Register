package com.example.register.activity.data.remote.models.request;

public class RegisterRequest {
    private String name;
    private String email;
    private String password;

    public RegisterRequest(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // Getters (optional if using Gson)
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
}
