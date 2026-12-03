package assignment_07;

import java.util.ArrayList;
import java.util.Scanner;

public class TaskA {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> arr = new ArrayList<>();
        int a = input.nextInt();
        for (int i = 0; i < a; i++) {
            int value = input.nextInt();
            arr.add(value);
        }

        for (int k = 0; k < a; k++) {
            if (arr.get(k) < 0) arr.set(k, 0);
        }

        for (int x : arr) System.out.print(x + " ");
    }
}
