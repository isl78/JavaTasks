package assignment_08;

import java.util.Scanner;

public class TaskB {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Point p1 = new Point(input.nextInt(), input.nextInt());
        Point p2 = new Point(input.nextInt(), input.nextInt());
        System.out.printf("%.2f", p1.getDistance(p2));
    }
}

interface distance {
    double getDistance(Point other);
}

class Point implements distance {
    int x, y;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public double getDistance(Point other) {
        return Math.sqrt((x - other.x) * (x - other.x) + (y - other.y) * (y - other.y));
    }
}
