package assignment_07;

import java.util.ArrayList;
import java.util.Scanner;

public class TaskG {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> arr = new ArrayList<>();

        int a = input.nextInt();
        for (int i = 0; i < a; i++) {
            int value = input.nextInt();
            arr.add(value);
        }

        for (int k = 0; k < arr.size(); k++) {
            int num = arr.get(k);
            int first = arr.indexOf(num);
            int second = arr.lastIndexOf(num);
            if (first != second) {
                while (arr.indexOf(num) != arr.lastIndexOf(num)) {
                    arr.remove(arr.lastIndexOf(num));
                }
            }
        }
        for (int x : arr) System.out.print(x + " ");
    }
}
