package assignment_07;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class TaskC {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> arr1 = new ArrayList<>();
        ArrayList<Integer> arr2 = new ArrayList<>();

        int a1 = input.nextInt();
        int a2 = input.nextInt();

        for (int i = 0; i < a1; i++) {
            int value = input.nextInt();
            arr1.add(value);
        }
        for (int i = 0; i < a2; i++) {
            int value = input.nextInt();
            arr2.add(value);
        }
        for (int i = 0; i < arr2.size(); i++) {
            arr1.add(arr2.get(i));
        }
        for (int x : arr1) System.out.print(x + " ");
    }
}
