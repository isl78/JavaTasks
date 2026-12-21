package assignment_08;

import java.util.ArrayList;
import java.util.Scanner;

public class TaskC {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        ArrayList<Rectangle> arr = new ArrayList<>();
        for (int i = 0; i < num; i++) {
            int w = input.nextInt();
            int h = input.nextInt();
            Rectangle r = new Rectangle(w, h);
            arr.add(r);
        }
        for (Rectangle x : arr) {
            System.out.println(x.area());
        }
    }
}

class Rectangle {
    int width, height;

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    int area() {
        return width * height;
    }
}