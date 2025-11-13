package org.example.pojoa.Ej1.readers;

import org.example.pojoa.Ej1.model.Student;
import java.util.Scanner;

public class StudentReader {
    private final Scanner scanner;

    public StudentReader(Scanner scanner){
        this.scanner = scanner;
    }

    public Student read(){
        System.out.println("Introduce los datos del estudiante");

        System.out.println("Nombre");
        String name = scanner.nextLine();

        System.out.println("surname");
        String surname = scanner.nextLine();

        System.out.println("direction");
        String direction = scanner.nextLine();

        Student student = new Student(name, surname, direction);
        return student;
    }

}
