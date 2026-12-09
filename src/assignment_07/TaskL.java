package assignment_07;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class TaskL {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> arr = new ArrayList<>();
        ArrayList<Integer> example = new ArrayList<>();
        ArrayList<Integer> arr2 = new ArrayList<>();

        int a = input.nextInt();
        for (int i = 0; i < a; i++) {
            int value = input.nextInt();
            arr.add(value);
        }

        while (arr.size() != 0) {
            int minOdd = Collections.min(arr);
            if (minOdd % 2 != 0) {
                arr2.add(minOdd);
                arr.remove(Integer.valueOf(minOdd));
            } else {
                example.add(minOdd);
                arr.remove(Integer.valueOf(minOdd));
            }
        }

        while (example.size() != 0) {
            int maxEven = Collections.max(example);
            arr2.add(maxEven);
            example.remove(Integer.valueOf(maxEven));
        }

        for (int x : arr2) System.out.print(x + " ");
    }
}

