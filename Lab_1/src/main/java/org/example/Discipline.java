package org.example;
import java.util.Objects;

public class Discipline
{

    private String name;
    private double grade;

    public Discipline(String name, double grade)
    {
        this.name = name;
        setGrade(grade);
    }

    public String getName()
    {
        return name;
    }

    public double getGrade()
    {
        return grade;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public void setGrade(double grade)
    {
        if (grade < 0 || grade > 12)
        {
            throw new IllegalArgumentException("Grade must be between 0 and 12");
        }
        this.grade = grade;
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o)
            return true;
        if (!(o instanceof Discipline that))
            return false;
        return Double.compare(grade, that.grade) == 0 && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(name, grade);
    }

    @Override
    public String toString()
    {
        return name + " : " + grade;
    }

}
