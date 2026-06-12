package org.example;

import org.junit.jupiter.api.Test;

import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import static org.mockito.Mockito.*;
import java.io.Writer;
import static org.junit.jupiter.api.Assertions.*;


public class FileManagerTest
{

    @Test
    void testExportStudents() throws Exception
    {
        FileManager fileManager = new FileManager();

        List<Student> students = new ArrayList<>();
        Student student = new Student("Ivan", 16);
        student.addDiscipline(new Discipline("Math", 10));
        students.add(student);

        StringWriter stringWriter = new StringWriter();

        Writer writer = spy(stringWriter);

        fileManager.exportStudents(students, writer);

        verify(writer, atLeastOnce()).write(anyInt());
        verify(writer, atLeastOnce()).flush();

        String result = stringWriter.toString();
        assertTrue(result.contains("Ivan"));
        assertTrue(result.contains("Math"));
    }

    @Test
    void testImportStudents() throws Exception
    {
        FileManager fileManager = new FileManager();

        String json = """
            [{"name":"Ivan","age":16,"disciplines":[{"name":"Math","grade":10.0}]}]
            """;

        Reader reader = spy(new StringReader(json));

        List<Student> students = fileManager.importStudents(reader);

        assertEquals(1, students.size());
        assertEquals("Ivan", students.get(0).getName());
        assertEquals(16, students.get(0).getAge());

        verify(reader, atLeastOnce()).read(any(char[].class), anyInt(), anyInt());
    }
}