package assignment_07;

import java.util.ArrayList;
import java.util.Scanner;

public class TaskD {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Double> arr = new ArrayList<>();
        int a = input.nextInt();
        for (int i = 0; i < a; i++) {
            double value = input.nextDouble();
            arr.add(value);
        }

        int cnt = 0;
        double sum = 0;

        for (int k = 0; k < a; k++) {
            if (arr.get(k) < 0) {
                sum += arr.get(k);
                cnt++;
            }
        }

        System.out.printf("%d %.2f", cnt, sum);

    }
}
