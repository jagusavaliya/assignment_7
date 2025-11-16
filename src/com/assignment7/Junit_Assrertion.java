
package com.assignment7;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class Junit_Assrertion {

    @Test
    public void testAssertions() {

        // 1. assertEquals
        String expected = "Hello";
        String actual = "Hello";
        assertEquals("Both strings should match", expected, actual);

        // 2. assertNotEquals
        assertNotEquals("Strings should not match", "Hello", "World");

        // 3. assertTrue
        assertTrue("Condition should be true", 10 > 5);

        // 4. assertFalse
        assertFalse("Condition should be false", 5 > 10);

        // 5. assertNull
        String name = null;
        assertNull("Name must be null", name);

        // 6. assertNotNull
        String city = "Surat";
        assertNotNull("City must not be null", city);

        // 7. assertSame (same reference)
        String s1 = "Java";
        String s2 = s1;
        assertSame("Both references must be same", s1, s2);

        // 8. assertNotSame (different objects)
        String x1 = new String("Test");
        String x2 = new String("Test");
        assertNotSame("References must be different", x1, x2);

        // 9. assertArrayEquals
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {1, 2, 3};
        assertArrayEquals("Both arrays must match", arr1, arr2);

        System.out.println("All Assert Tests Completed Successfully!");
    }
}
