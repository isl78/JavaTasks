package assignment_08;

import java.util.ArrayList;
import java.util.Scanner;

public class TaskG {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        ArrayList<StudentN> arr = new ArrayList<>();
        for (int i = 0; i < num; i++) {
            String n = input.next();
            int math = input.nextInt();
            int physics = input.nextInt();
            int chemistry = input.nextInt();
            StudentN s = new StudentN(n, math, physics, chemistry);
            arr.add(s);
        }
        for (StudentN x : arr) {
            if (x.hasPassed()) System.out.printf("%s %.2f\n", x.name, x.average());
        }
    }
}

class StudentN {
    String name;
    int mathScore, physicsScore, chemistryScore;

    StudentN(String name, int mathScore, int physicsScore, int chemistryScore) {
        this.name = name;
        this.mathScore = mathScore;
        this.physicsScore = physicsScore;
        this.chemistryScore = chemistryScore;
    }

    double average() {
        return (double) (mathScore + physicsScore + chemistryScore) / 3;
    }

    boolean hasPassed() {
        return mathScore >= 50 && physicsScore >= 50 && chemistryScore >= 50;
    }
}