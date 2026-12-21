package assignment_08;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class TaskD {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        ArrayList<Integer> arr1 = new ArrayList<>();
        ArrayList<String> arr2 = new ArrayList<>();
        for (int i = 0; i < num; i++) {
            String ct = input.next();
            int tmp = input.nextInt();
            Temperature t = new Temperature(ct, tmp);
            arr1.add(t.getTmp());
            arr2.add(t.getCt());
        }
        int mx = Collections.max(arr1);
        for (int k = 0; k < arr1.size(); k++) {
            if (mx == arr1.get(k)) System.out.println(arr2.get(k) + " " + mx);
        }
    }
}

class Temperature {
    String city;
    int temperature;

    Temperature(String city, int temperature) {
        this.city = city;
        this.temperature = temperature;
    }

    int getTmp() {
        return temperature;
    }

    String getCt() {
        return city;
    }
}