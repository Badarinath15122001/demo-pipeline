package com.example;

import org.junit.jupiter.api.Test;

import com.example.App;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SuppressWarnings("unused")
public class AppTest {

    @Test
    void testGreet() {
        App app = new App();
        String result = app.greet("World");
        assertEquals("Hello, World", result);
    }
}
