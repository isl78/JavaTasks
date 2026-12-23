package assignment_08;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class TaskK {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();
        ArrayList<Date> allDates = new ArrayList<>();
        for (int i = 0; i < num; i++) {
            int d = input.nextInt();
            int m = input.nextInt();
            int y = input.nextInt();
            Date ddd = new Date(d, m, y);
            if (ddd.isValidDate()) {
                allDates.add(ddd);
            } else {
                System.out.println("Invalid date");
            }
        }

        // CHECK
        Date d1 = new Date(19, 6, 2029);
        System.out.println(d1.isValidDate());

        Date d2 = new Date(119, 76, 2029);
        System.out.println(d2.isValidDate());

        d2.updateDate(2, 8, 2028);
        System.out.println(d2.printDate());
        System.out.println(d2.getDayOfWeek());

        System.out.println(d1.calculateDifference(d2));

        for (Date x : allDates) {
            System.out.println(x.printDate());
        }
        Collections.sort(allDates);
        for (Date x : allDates) {
            System.out.println(x.printDate());
        }
    }
}

class Date implements Comparable<Date> {
    int day, month, year;

    Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    boolean isLeapYear(int year) {
        return (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0));
    }

    boolean isValidDate() {
        return isValidDate(day, month, year);
    }

    boolean isValidDate(int d, int m, int y) {
        if ((d >= 1 && d <= 31) && (m >= 1 && m <= 12) && y >= 1) {
            if ((m >= 1 && m <= 7 && m % 2 == 1) || (m >= 8 && m <= 12 && m % 2 == 0)) {
                return d <= 31;
            } else if (m == 4 || m == 6 || m == 9 || m == 11) {
                return d <= 30;
            } else {
                return (isLeapYear(y) && (d <= 29)) || d <= 28;
            }
        }
        return false;
    }

    void updateDate(int d, int m, int y) {
        if (isValidDate(d, m, y)) {
            day = d;
            month = m;
            year = y;
        } else {
            System.out.println("Invalid date");
        }
    }

    String getDayOfWeek() {
        if (!isValidDate()) return "Invalid date";
        LocalDate date = LocalDate.of(year, month, day);
        String name = date.getDayOfWeek().toString();
        return name.charAt(0) + name.substring(1).toLowerCase();
    }

    long toDayNumber() {
        long y = year - 1;
        long leapYears = y / 4 - y / 100 + y / 400;
        long days = y * 365 + leapYears;
        for (int m = 1; m < month; m++) {
            if (m == 2) {
                days += isLeapYear(year) ? 29 : 28;
            } else if (m == 4 || m == 6 || m == 9 || m == 11) {
                days += 30;
            } else {
                days += 31;
            }
        }
        days += day - 1;
        return days;
    }

    long calculateDifference(Date otherDate) {
        if (!isValidDate() || !otherDate.isValidDate()) throw new IllegalArgumentException("Invalid date");
        return Math.abs(toDayNumber() - otherDate.toDayNumber());
    }

    String printDate() {
        if (!isValidDate()) return "Invalid date";
        String[] months = {
                "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"
        };
        return months[month - 1] + " " + day + ", " + year;
    }

    public int compareTo(Date other) {
        if (year != other.year) return year - other.year;
        else if (month != other.month) return month - other.month;
        return day - other.day;
    }
}