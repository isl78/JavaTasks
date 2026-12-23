package assignment_08;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class TaskJ {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        input.nextLine();
        ArrayList<Book> books = new ArrayList<>();
        for (int i = 0; i < num; i++) {
            String line = input.nextLine();
            String[] splitRes = line.trim().split("\\s+");
            ArrayList<String> arr = new ArrayList<>(Arrays.asList(splitRes));
            int year = Integer.parseInt(arr.get(arr.size() - 1));
            arr.remove(arr.size() - 1);
            String author = arr.get(arr.size() - 1);
            arr.remove(arr.size() - 1);
            String title = String.join(" ", arr);
            Book bk = new Book(title, author, year);
            books.add(bk);
        }
        for (Book x : books) {
            if (x.isBigger()) System.out.println(x);
        }
    }
}

class Book {
    String title;
    String author;
    int year;

    Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    boolean isBigger() {
        return year > 2000;
    }

    public String toString() {
        return title + " " + author + " " + year;
    }
}