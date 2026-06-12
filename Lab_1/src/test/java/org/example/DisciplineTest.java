package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DisciplineTest
{

    @Test
    void testCorrectGrade()
    {

        Discipline discipline = new Discipline("Math", 10);

        assertEquals(10, discipline.getGrade());
    }

    @Test
    void testInvalidGrade()
    {

        assertThrows(IllegalArgumentException.class, () -> new Discipline("Math", 20));
    }

    @Test
    void testSetGrade()
    {

        Discipline discipline = new Discipline("Math", 8);

        discipline.setGrade(11);

        assertEquals(11, discipline.getGrade());
    }

}