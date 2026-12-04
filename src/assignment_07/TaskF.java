package assignment_07;

import java.util.ArrayList;
import java.util.Scanner;

public class TaskF {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> arr = new ArrayList<>();

        int a = input.nextInt();
        for (int i = 0; i < a; i++) {
            int value = input.nextInt();
            arr.add(value);
        }

        for (int k = 0; k < arr.size() / 2; k++) {
            int old = arr.get(k);
            arr.set(k, arr.get(arr.size() - 1 - k));
            arr.set(arr.size() - 1 - k, old);
        }

        for (int x : arr) System.out.print(x + " ");
    }
}
