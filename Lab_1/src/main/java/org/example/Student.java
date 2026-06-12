package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Student
{

    private static int counter = 0;
    private final int id;
    private String name;
    private int age;
    private List<Discipline> disciplines = new ArrayList<>();

    public Student(String name, int age)
    {
        this.id = ++counter;
        this.name = name;
        this.age = age;
    }
    public String getName() { return name; }

    public int getAge() { return age; }

    public void setName(String name) { this.name = name; }

    public void setAge(int age)
    {
        if (age < 6 || age > 18)
            throw new IllegalArgumentException("Age must be between 6 and 18");
        this.age = age;
    }
    public int getId()
    {
        return id;
    }

    public void addDiscipline(Discipline discipline)
    {
        disciplines.add(discipline);
    }

    public void removeDiscipline(String disciplineName)
    {
        disciplines.removeIf(d -> d.getName().equalsIgnoreCase(disciplineName));
    }

    public double calculateAverageGrade()
    {
        if (disciplines.isEmpty()) return 0;
        double sum = 0;
        for (Discipline discipline : disciplines) sum += discipline.getGrade();
        return sum / disciplines.size();
    }

    public List<Discipline> getDisciplines() { return disciplines; }

    public static void setCounter(int value)
    {
        counter = value;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student student)) return false;
        return id == student.id;
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(id);
    }

    @Override
    public String toString()
    {
        return "[" + id + "] " + name + " (" + age + ")";
    }
}