package assignment_07;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class TaskK {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> arr = new ArrayList<>();

        String[] a = input.nextLine().split("\\s+");

        for (int i = 0; i < a.length; i++) {
            arr.add(Integer.valueOf(a[i]));
        }

        Collections.sort(arr);
        for (int x : arr) System.out.print(x + " ");
    }
}
