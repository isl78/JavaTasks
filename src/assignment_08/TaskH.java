package assignment_08;

import java.util.Scanner;

public class TaskH {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Fraction fr1 = new Fraction(input.nextInt(), input.nextInt());
        Fraction fr2 = new Fraction(input.nextInt(), input.nextInt());
        System.out.println(fr1.sum(fr2));
    }
}

class Fraction {
    int num;
    int den;

    Fraction(int num, int den) {
        this.num = num;
        this.den = den;
    }

    int gcd(int up, int bottom) {
        if (up == 0) return bottom;
        int mn = Math.min(up, bottom);
        for (int i = mn; i > 0; i--) {
            if (up % i == 0 && bottom % i == 0) {
                return i;
            }
        }
        return 1;
    }

    String sum(Fraction other) {
        int up = ((num * other.den) + (other.num * den));
        int bottom = (den * other.den);
        int gcd = gcd(Math.abs(up), Math.abs(bottom));
        up /= gcd;
        bottom /= gcd;
        return up + "/" + bottom;
    }

}