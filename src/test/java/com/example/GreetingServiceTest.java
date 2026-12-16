package com.example;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class GreetingServiceTest {
    @Test
    public void greetsGivenName() {
        assertEquals("Hello, Java!", new GreetingService().greet("Java"));
    }

    @Test
    public void greetsWhenNameIsBlank() {
        assertEquals("Hello, DevOps learners!", new GreetingService().greet(" "));
    }
}
