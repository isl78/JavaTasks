package assignment_07;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class TaskH {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> arr = new ArrayList<>();

        int a = input.nextInt();
        for (int i = 0; i < a; i++) {
            int value1 = input.nextInt();
            arr.add(value1);
        }
        int mn = Collections.min(arr) / 2;
        ArrayList<Integer> arr2 = new ArrayList<>();
        for (int i = 0; i < a; i++) {
            int value2 = arr.get(i) - mn;
            arr2.add(value2);
        }
        for (int x : arr2) System.out.print(x+" ");
    }
}
