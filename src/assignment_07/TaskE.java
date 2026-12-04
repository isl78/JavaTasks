package assignment_07;

import java.util.ArrayList;
import java.util.Scanner;

public class TaskE {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> arr = new ArrayList<>();
        int a = input.nextInt();
        for (int i = 0; i < a; i++) {
            int value = input.nextInt();
            arr.add(value);
        }

        int left = arr.get(0);
        for (int i = 1; i < a; i++) {
            int old = arr.get(i);
            arr.set(i, left);
            left = old;
        }
        arr.set(0, left);

        for (int x : arr) System.out.print(x + " ");
    }
}
