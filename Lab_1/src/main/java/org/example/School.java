package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class School
{

    private String name;
    private List<Student> students = new ArrayList<>();

    public School(String name)
    {
        this.name = name;
    }

    public void addStudent(Student student)
    {
        students.add(student);
    }

    public void removeStudent(int id) {
        students.removeIf(s -> s.getId() == id);
    }

    public Student findStudentId(int id) {
        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElse(null);
    }
    public Student findStudent(String studentName)
    {
        return students.stream()
                .filter(s -> s.getName().equalsIgnoreCase(studentName))
                .findFirst()
                .orElse(null);
    }

    public double calculateSchoolAverage()
    {

        if (students.isEmpty())
        {
            return 0;
        }

        double sum = 0;

        for (Student student : students)
        {
            sum += student.calculateAverageGrade();
        }

        return sum / students.size();
    }

    public List<Student> getStudents()
    {
        return students;
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o) return true;
        if (!(o instanceof School school)) return false;
        return Objects.equals(name, school.name);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(name);
    }

}