package assignment_07;

import java.util.ArrayList;
import java.util.Scanner;

public class TaskI {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> arr = new ArrayList<>();
        ArrayList<Integer> arr2 = new ArrayList<>();
        int a = input.nextInt();
        while (a != 0) {
            arr.add(a);
            a = input.nextInt();
        }
        for (int i = arr.size() - 1; i >= 0; i--) {
            if (arr.get(i) < 0) continue;
            else arr2.add(arr.get(i));
        }
        for (int x : arr2) System.out.print(x + " ");
    }
}
