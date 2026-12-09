package assignment_07;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class TaskJ {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> arr = new ArrayList<>();

        int a = input.nextInt();
        for (int i = 0; i < a; i++) {
            String value = input.next();
            arr.add(value);
        }
        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i).length() < 4) {
                arr.remove(i);
                i--;
            }
        }

        Collections.sort(arr);
        for (String x : arr) System.out.print(x + " ");
    }
}
