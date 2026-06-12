package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentTest
{
    @AfterEach
    void resetCounter()
    {
        Student.setCounter(0);
    }

    @Test
    void testAverageGrade()
    {

        Student student = new Student("Ivan", 16);

        student.addDiscipline(new Discipline("Math", 10));
        student.addDiscipline(new Discipline("Physics", 8));

        assertEquals(9, student.calculateAverageGrade());
    }

    @Test
    void testAverageWithoutDisciplines()
    {

        Student student = new Student("Ivan", 16);

        assertEquals(0, student.calculateAverageGrade());
    }

    @Test
    void testInvalidAge()
    {
        Student student = new Student("Ivan", 16);

        assertThrows(IllegalArgumentException.class, () -> student.setAge(-1));

        assertThrows(IllegalArgumentException.class, () -> student.setAge(5));

        assertThrows(IllegalArgumentException.class, () -> student.setAge(19));
    }

    @Test
    void testUniqueIds() {
        Student s1 = new Student("Ivan", 16);
        Student s2 = new Student("Ivan", 16);
        assertNotEquals(s1.getId(), s2.getId());
    }
}