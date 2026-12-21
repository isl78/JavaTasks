package assignment_08;

import java.util.Scanner;

public class TaskF {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        for (int i = 0; i < num; i++) {
            int rd = input.nextInt();
            Circle c = new Circle(rd);
            System.out.printf("%.2f %.2f\n", c.area(), c.circumference());
        }
    }
}

class Circle {
    int radius;

    Circle(int radius) {
        this.radius = radius;
    }

    double area() {
        return Math.PI * radius * radius;
    }

    double circumference() {
        return 2 * Math.PI * radius;
    }
}