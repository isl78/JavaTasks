package assignment_07;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class TaskO {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> arr = new ArrayList<>();
        int a = input.nextInt();

        for (int i = 0; i < a; i++) {
            int value = input.nextInt();
            arr.add(value);
        }

        ArrayList<Integer> arr2 = new ArrayList<>();
        arr2.addAll(arr);
        Collections.sort(arr2);
        int mn = Math.abs(arr2.get(0) - arr2.get(1));
        int ind1 = arr2.get(0);
        int ind2 = arr2.get(1);
        for (int i = 1; i < arr2.size() - 1; i++) {
            int distance = Math.abs(arr2.get(i) - arr2.get(i + 1));
            if (distance < mn) {
                mn = distance;
                ind1 = arr2.get(i);
                ind2 = arr2.get(i + 1);
            }
        }

        System.out.println(mn);
        for (int k = 0; k < a; k++) {
            if (ind1 == arr.get(k)) System.out.print((k + 1) + " ");
            else if (ind2 == arr.get(k)) System.out.print((k + 1) + " ");
        }
    }
}

