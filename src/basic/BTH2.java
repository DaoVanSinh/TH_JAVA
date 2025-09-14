package basic;

import java.util.Scanner;

public class BTH2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double res = (double) n / (n + 1);
        System.out.println(res);
    }
}
