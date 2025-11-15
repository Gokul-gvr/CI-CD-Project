package com.example.web;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HelloServletTest {
    
    @Test
    public void testSample() {
        assertTrue(true, "Sample test should always pass");
    }
    
    @Test
    public void testAddition() {
        assertEquals(4, 2 + 2, "Basic math should work");
    }
}
