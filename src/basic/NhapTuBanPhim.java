package basic;

import java.util.Scanner;

public class NhapTuBanPhim {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = 2, b = 3;

        char kyTu = sc.next().charAt(0);
        char kyTu2 = Character.toUpperCase(kyTu);
        System.out.println(kyTu2);
        int ketQua = (int) Math.pow(a, b);
        System.out.println(ketQua);

        //Math
        //Hàm pow trả về kiểu double hoặc sẽ phải ép kiểu
        //Math.sqrt(a) căn bậc 2
        //Math.cbrt(a) căn bậc 3
        //Math.abs(a) trị tuyệt đối
        //Math.ceil(a) làm tròn lên
        //Math.floor(a) làm tròn xuống
        //Math.round(a) làm tròn số
        //Math.max(a,b) trả về số lớn hơn
        //Math.min(a,b) trả về số nhỏ hơn
        //Math.random() trả về số ngẫu nhiên từ 0 đến 1
        //Math.PI hằng số pi
        //Math.E hằng số e
        //Math.log(a) logarit tự nhiên
        //Math.log10(a) logarit cơ số 10
        //Math.sin(a) sin
        //Math.cos(a) cos
        //Math.tan(a) tan
        //Math.asin(a) arc sin
        //Math.acos(a) arc cos
        //Math.atan(a) arc tan
        //Math.toRadians(a) đổi từ độ sang radian
        //Math.toDegrees(a) đổi từ radian sang độ
        // if(character.isLowerCase(kyTu)) check ki tu in thuong
        // if(character.isUpperCase(kyTu)) check ki tu in hoa
        // if(Character.isALetter(kyTu)) check ki tu la chu cai
        // if(Character.isDigit(kyTu)) check ki tu la so
        if (Character.isLowerCase(kyTu)) {
            System.out.println("Ky tu in thuong");
        } else {
            System.out.println("Ky tu khong phai in thuong");
        }
        if ((kyTu >= 65) && (kyTu <= 90)) {
            System.out.println("In hoa");
        }

        if (kyTu >= 'A' && kyTu <= 'Z') {
            System.out.println("Ky tu in hoa");
        } else {
            System.out.println("Ky tu khong phai in hoa");
        }

        char kyTu1 = (char) (kyTu - 32);
        System.out.println(kyTu1);

    }
}
