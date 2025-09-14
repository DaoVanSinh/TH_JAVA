package basic;

import java.util.Scanner;

public class BTH3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("So nho nhat chia het cho b khong vuot qua a la : " + (a + b - 1) / b * b);
        int ans;
        if (a % b == 0) {
            ans = a;
        } else {
            ans = a + (b - a % b);
        }
        System.out.println(ans);
    }
}
