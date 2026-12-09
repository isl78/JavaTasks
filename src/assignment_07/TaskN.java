package assignment_07;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class TaskN {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> arr = new ArrayList<>();

        int a = input.nextInt();
        for (int i = 0; i < a; i++) {
            String value = input.next();
            arr.add(value);
        }

        Collections.sort(arr);
        for (String x : arr) System.out.println(x);
    }
}
