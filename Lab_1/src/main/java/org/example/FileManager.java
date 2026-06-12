package org.example;

import com.google.gson.Gson;
import java.io.Reader;
import java.io.Writer;
import java.io.IOException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class FileManager
{

    private final Gson gson = new Gson();

    public void exportStudents(
            List<Student> students,
            Writer writer
    )
            throws IOException
    {

        students.sort(Comparator.comparing(Student::getName));

        gson.toJson(students, writer);

        writer.flush();
    }

    public List<Student> importStudents(Reader reader)
    {
        Student[] students = gson.fromJson(reader, Student[].class);
        List<Student> list = Arrays.asList(students);

        int maxId = list.stream()
                .mapToInt(Student::getId)
                .max()
                .orElse(0);

        Student.setCounter(maxId);

        return list;
    }
}

