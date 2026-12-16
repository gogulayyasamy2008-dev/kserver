package com.example;

public class GreetingService {
    public String greet(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Hello, DevOps learners!";
        }
        return "Hello, " + name.trim() + "!";
    }
}
