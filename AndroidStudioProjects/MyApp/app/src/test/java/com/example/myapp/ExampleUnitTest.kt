package com.example.myapp

import org.junit.Test
import org.junit.Assert.*

class AppUnitTest {

    // Test1: greeting message is not empty
    @Test
    fun greetingMessage_isNotEmpty() {
        val greeting = "Good Morning, Name"
        assertFalse("Greeting should not be empty", greeting.isEmpty())
    }

    // Test2: notification label is correct
    @Test
    fun notificationLabel_isCorrect() {
        val label = "Due on Monday"
        assertEquals("Due on Monday", label)
    }

    // Test3: course name is not blank
    @Test
    fun courseName_isNotBlank() {
        val course = "CSS - 101"
        assertTrue("Course name should not be blank", course.isNotBlank())
    }
}