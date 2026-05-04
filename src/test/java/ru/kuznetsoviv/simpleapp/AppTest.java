package ru.kuznetsoviv.simpleapp;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit test for simple App.
 */
public class AppTest {

    @Test
    void testGreet() {
        assertEquals("Hello, World!", App.greet("World"));
        assertEquals("Hello, GitHub!", App.greet("GitHub"));
    }
    
}
