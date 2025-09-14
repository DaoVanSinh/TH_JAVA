package basic;

import java.util.Scanner;

public class BTH1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap vao 5 so nguyen: ");
        long a, b, c, d, e;
        a = sc.nextLong();
        b = sc.nextLong();
        c = sc.nextLong();
        d = sc.nextLong();
        e = sc.nextLong();

        long min1 = a;
        if (min1 > b) {
            min1 = b;
        }
        if (min1 > c) {
            min1 = c;
        }
        if (min1 > d) {
            min1 = d;
        }
        if (min1 > e) {
            min1 = e;
        }

        if (a == min1) {
            System.out.println(Math.min(Math.min(b, c), Math.min(d, e)));
        } else if (b == min1) {
            System.out.println(Math.min(Math.min(a, c), Math.min(d, e)));
        } else if (c == min1) {
            System.out.println(Math.min(Math.min(a, b), Math.min(d, e)));
        } else if (d == min1) {
            System.out.println(Math.min(Math.min(a, b), Math.min(c, e)));
        } else {
            System.out.println(Math.min(Math.min(a, b), Math.min(c, d)));
        }
    }
}
