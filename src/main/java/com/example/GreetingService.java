package com.example;

public class GreetingService {
    public String greet(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Hello, DevOps learner!";
        }
        return "Hello, " + name.trim() + "!";
    }
}
