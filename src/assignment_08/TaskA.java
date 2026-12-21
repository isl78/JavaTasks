package assignment_08;

import java.util.ArrayList;
import java.util.Scanner;

public class TaskA {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        ArrayList<Student> arr = new ArrayList<>();
        for (int i = 0; i < num; i++) {
            String name = input.next();
            String surname = input.next();
            int grade = input.nextInt();
            Student s = new Student(name, surname, grade);
            arr.add(s);
        }
        for (Student x : arr) x.gradeCheck();
    }
}

class Student {
    String name, surname;
    int grade;

    Student(String name, String surname, int grade) {
        this.name = name;
        this.surname = surname;
        this.grade = grade;
    }

    void gradeCheck() {
        if (grade > 75) System.out.println(name + " " + surname + " " + grade);
    }
}
