package assignment_07;

import java.util.ArrayList;
import java.util.Scanner;

public class TaskB {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> arr = new ArrayList<>();
        int a = input.nextInt();
        for (int i = 0; i < a; i++) {
            String value = input.next();
            arr.add(value);
        }

        int cnt = 0;
        for (String x : arr) {
            if (x.startsWith("A")) cnt++;
        }
        System.out.println(cnt);
    }
}
