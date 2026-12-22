package assignment_08;

import java.util.ArrayList;
import java.util.Scanner;

public class TaskI {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        ArrayList<Employee> namesAndAge = new ArrayList<>();
        int sum = 0;
        for (int i = 0; i < num; i++) {
            String n = input.next();
            int s = input.nextInt();
            Employee e = new Employee(n, s);
            namesAndAge.add(e);
            sum += s;
        }
        double avg = (double) sum / num;
        for (Employee z : namesAndAge) {
            if (z.theMostRich(avg)) System.out.println(z.name);
        }
    }
}

class Employee {
    String name;
    int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    boolean theMostRich(double avg) {
        return salary > avg;
    }
}