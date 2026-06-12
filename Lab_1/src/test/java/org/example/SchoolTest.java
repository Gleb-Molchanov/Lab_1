package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.*;

public class SchoolTest
{

    @AfterEach
    void resetCounter()
    {
        Student.setCounter(0);
    }

    @Test
    void testSchoolAverage()
    {

        School school = new School("Test");

        Student s1 = new Student("Ivan", 16);
        s1.addDiscipline(new Discipline("Math", 10));

        Student s2 = new Student("Petro", 17);
        s2.addDiscipline(new Discipline("Physics", 8));

        school.addStudent(s1);
        school.addStudent(s2);

        assertEquals(9, school.calculateSchoolAverage());
    }

    @Test
    void testFindStudent()
    {

        School school = new School("Test");

        Student student = new Student("Ivan", 16);

        school.addStudent(student);

        assertEquals(student, school.findStudent("Ivan"));
    }

    @Test
    void testRemoveStudent()
    {

        School school = new School("Test");

        Student student = new Student("Ivan", 16);

        school.addStudent(student);

        school.removeStudent(student.getId());

        assertTrue(school.getStudents().isEmpty());
    }

}