package assignment_07;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class TaskM {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> arr = new ArrayList<>();
        int a = input.nextInt();
        ArrayList<Integer> arr2 = new ArrayList<>(Collections.nCopies(a, 0));


        for (int i = 0; i < a; i++) {
            int value = input.nextInt();
            arr.add(value);
        }

        Collections.sort(arr);
        int left = 0;
        int right = arr.size() - 1;
        for (int k = 0; k < a; k++) {
            if (k % 2 == 0) {
                arr2.set(left, arr.get(k));
                left++;
            } else {
                arr2.set(right, arr.get(k));
                right--;
            }
        }

        for (int x : arr2) System.out.print(x + " ");
    }
}