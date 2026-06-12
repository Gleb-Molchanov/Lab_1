package org.example;

import java.util.Scanner;
import java.io.FileReader;
import java.io.FileWriter;

public class Main
{

    public static void main(String[] args)
    {

        School school = new School("School №1");
        FileManager fileManager = new FileManager();
        Scanner scanner = new Scanner(System.in);

        while (true)
        {

            System.out.println("\n===== SCHOOL SYSTEM =====");
            System.out.println("1. Add student");
            System.out.println("2. Remove student");
            System.out.println("3. Add discipline to student");
            System.out.println("4. Remove discipline from student");
            System.out.println("5. Update student");
            System.out.println("6. Update discipline");
            System.out.println("7. Show students");
            System.out.println("8. School average");
            System.out.println("9. Export students");
            System.out.println("10. Import students");
            System.out.println("11. Exit");

            int choice;
            while (true)
            {
                System.out.print("Choose option: ");
                if (scanner.hasNextInt())
                {
                    choice = scanner.nextInt();
                    scanner.nextLine();
                    if (choice >= 1 && choice <= 11) break;
                    else System.out.println("Please enter number from 1 to 11!");
                }
                else
                {
                    System.out.println("Invalid input! Enter a number.");
                    scanner.nextLine();
                }
            }

            switch (choice)
            {

                case 1 ->
                {
                    String name;
                    while (true)
                    {
                        System.out.print("Student name: ");
                        name = scanner.nextLine();
                        if (name.matches("[a-zA-Zа-яА-ЯіІїЇєЄ\\s]+")) break;
                        else System.out.println("Name must contain only letters!");
                    }

                    int age;
                    while (true)
                    {
                        System.out.print("Age: ");
                        if (scanner.hasNextInt())
                        {
                            age = scanner.nextInt();
                            scanner.nextLine();
                            if (age >= 6 && age <= 18) break;
                            else System.out.println("Age must be between 6 and 18!");
                        }
                        else
                        {
                            System.out.println("Invalid input! Enter a number.");
                            scanner.nextLine();
                        }
                    }

                    Student student = new Student(name, age);
                    school.addStudent(student);
                    System.out.println("Student added! ID: " + student.getId());
                }

                case 2 ->
                {
                    if (school.getStudents().isEmpty())
                    {
                        System.out.println("No students found.");
                        break;
                    }
                    printStudentList(school);
                    Student student = selectStudent(scanner, school);
                    if (student == null) break;
                    school.removeStudent(student.getId());
                    System.out.println("Student removed!");
                }

                case 3 ->
                {
                    if (school.getStudents().isEmpty())
                    {
                        System.out.println("No students found.");
                        break;
                    }
                    printStudentList(school);
                    Student student = selectStudent(scanner, school);
                    if (student == null) break;

                    String disciplineName;
                    while (true)
                    {
                        System.out.print("Discipline name: ");
                        disciplineName = scanner.nextLine();
                        if (disciplineName.matches("[a-zA-Zа-яА-ЯіІїЇєЄ\\s]+")) break;
                        else System.out.println("Discipline name must contain only letters!");
                    }

                    double grade;
                    while (true)
                    {
                        System.out.print("Grade (0-12): ");
                        if (scanner.hasNextDouble())
                        {
                            grade = scanner.nextDouble();
                            scanner.nextLine();
                            if (grade >= 0 && grade <= 12) break;
                            else System.out.println("Grade must be between 0 and 12!");
                        }
                        else
                        {
                            System.out.println("Invalid input! Enter a number.");
                            scanner.nextLine();
                        }
                    }

                    student.addDiscipline(new Discipline(disciplineName, grade));
                    System.out.println("Discipline added!");
                }

                case 4 ->
                {
                    if (school.getStudents().isEmpty())
                    {
                        System.out.println("No students found.");
                        break;
                    }
                    printStudentList(school);
                    Student student = selectStudent(scanner, school);
                    if (student == null) break;

                    System.out.print("Discipline name: ");
                    String disciplineName = scanner.nextLine();
                    student.removeDiscipline(disciplineName);
                    System.out.println("Discipline removed!");
                }

                case 5 ->
                {
                    if (school.getStudents().isEmpty())
                    {
                        System.out.println("No students found.");
                        break;
                    }
                    printStudentList(school);
                    Student student = selectStudent(scanner, school);
                    if (student == null) break;

                    String newName;
                    while (true)
                    {
                        System.out.print("New name: ");
                        newName = scanner.nextLine();
                        if (newName.matches("[a-zA-Zа-яА-ЯіІїЇєЄ\\s]+")) break;
                        else System.out.println("Name must contain only letters!");
                    }

                    int newAge;
                    while (true)
                    {
                        System.out.print("New age: ");
                        if (scanner.hasNextInt())
                        {
                            newAge = scanner.nextInt();
                            scanner.nextLine();
                            if (newAge >= 6 && newAge <= 18) break;
                            else System.out.println("Age must be between 6 and 18!");
                        }
                        else
                        {
                            System.out.println("Invalid input!");
                            scanner.nextLine();
                        }
                    }

                    student.setName(newName);
                    student.setAge(newAge);
                    System.out.println("Student updated!");
                }

                case 6 ->
                {
                    if (school.getStudents().isEmpty())
                    {
                        System.out.println("No students found.");
                        break;
                    }
                    printStudentList(school);
                    Student student = selectStudent(scanner, school);
                    if (student == null) break;

                    if (student.getDisciplines().isEmpty())
                    {
                        System.out.println("No disciplines found.");
                        break;
                    }

                    System.out.println("Disciplines:");
                    for (Discipline d : student.getDisciplines())
                    {
                        System.out.println("  " + d);
                    }

                    System.out.print("Enter discipline name: ");
                    String disciplineName = scanner.nextLine();

                    Discipline foundDiscipline = null;
                    for (Discipline d : student.getDisciplines())
                    {
                        if (d.getName().equalsIgnoreCase(disciplineName))
                        {
                            foundDiscipline = d;
                            break;
                        }
                    }

                    if (foundDiscipline == null)
                    {
                        System.out.println("Discipline not found!");
                        break;
                    }

                    String newDisciplineName;
                    while (true)
                    {
                        System.out.print("New discipline name: ");
                        newDisciplineName = scanner.nextLine();
                        if (newDisciplineName.matches("[a-zA-Zа-яА-ЯіІїЇєЄ\\s]+")) break;
                        else System.out.println("Name must contain only letters!");
                    }

                    double newGrade;
                    while (true)
                    {
                        System.out.print("New grade: ");
                        if (scanner.hasNextDouble())
                        {
                            newGrade = scanner.nextDouble();
                            scanner.nextLine();
                            if (newGrade >= 0 && newGrade <= 12) break;
                            else System.out.println("Grade must be between 0 and 12!");
                        }
                        else
                        {
                            System.out.println("Invalid input!");
                            scanner.nextLine();
                        }
                    }

                    foundDiscipline.setName(newDisciplineName);
                    foundDiscipline.setGrade(newGrade);
                    System.out.println("Discipline updated!");
                }

                case 7 ->
                {
                    if (school.getStudents().isEmpty()) {
                        System.out.println("No students found.");
                    }
                    else
                    {
                        for (Student student : school.getStudents())
                        {
                            System.out.println("\n" + student);
                            System.out.println("Average grade: " + student.calculateAverageGrade());
                            if (student.getDisciplines().isEmpty())
                            {
                                System.out.println("  No disciplines.");
                            }
                            else
                            {
                                for (Discipline d : student.getDisciplines())
                                {
                                    System.out.println("  " + d);
                                }
                            }
                        }
                    }
                }

                case 8 -> System.out.println("School average: " + school.calculateSchoolAverage());

                case 9 ->
                {
                    try (FileWriter writer = new FileWriter("students.json"))
                    {
                        fileManager.exportStudents(school.getStudents(), writer);
                        System.out.println("Students exported successfully!");
                    }
                    catch (Exception e)
                    {
                        System.out.println("Export error: " + e.getMessage());
                    }
                }

                case 10 ->
                {
                    try (FileReader reader = new FileReader("students.json"))
                    {
                        school.getStudents().clear();
                        school.getStudents().addAll(fileManager.importStudents(reader));
                        System.out.println("Students imported successfully!");
                    }
                    catch (Exception e)
                    {
                        System.out.println("Import error: " + e.getMessage());
                    }
                }

                case 11 ->
                {
                    System.out.println("Program finished.");
                    return;
                }
            }
        }
    }


    private static void printStudentList(School school)
    {
        System.out.println("Students:");
        for (Student s : school.getStudents())
        {
            System.out.println("  " + s);
        }
    }


    private static Student selectStudent(Scanner scanner, School school)
    {
        while (true)
        {
            System.out.print("Enter student ID: ");
            if (scanner.hasNextInt())
            {
                int id = scanner.nextInt();
                scanner.nextLine();
                Student student = school.findStudentId(id);
                if (student != null) return student;
                else System.out.println("Student with this ID not found!");
            }
            else
            {
                System.out.println("Invalid input! Enter a number.");
                scanner.nextLine();
            }
        }
    }
}