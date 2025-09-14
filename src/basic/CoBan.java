package basic;

public class CoBan {

    public static void main(String[] args) {
        System.out.println(Integer.MIN_VALUE + " -> " + Integer.MAX_VALUE); // ALT + SHIFT + FORMAT
        System.out.println(Long.MIN_VALUE + " -> " + Long.MAX_VALUE);
        //float : 4 byte
        //double : 8 byte
        //char : 2 byte
        //int : 4 byte
        //String : tham chieu
        //boolean : true/false

        // and : &&
        // or : ||
        // not : !
        // Kieu_du_lieu tenBien;
        //if(dieuKienSoSanh)
        int a = 100;
        int b = 200;
        int tong = ++a + b;
        int hieu = ++a - b++;
        int tich = a * b;
        float thuong = (float) a / b;
        int du = a % b;
        boolean soSanh = (a < b) && (a > b);
        boolean soSanh1 = (a < b) || (a > b);
        System.out.println(soSanh);
        System.out.println(soSanh1);

        System.out.println("tong = " + tong + "\nhieu = " + hieu + "\ntich = " + tich + "\nthuong = " + thuong);

        int banKinh = 200;
        long dienTich = 1000L;
        float thuNhap = 3.14f;         // tu khoi tao
        double thuNhapCaNhan = 5000d;
        char kyTu = 'A';
        boolean kiemTra = true;
        String hoTen = "Nguyen Van A";

        System.out.println(banKinh);
        System.out.println(dienTich);
        System.out.println(thuNhap);
        System.out.println(thuNhapCaNhan);
        System.out.println(kyTu);
        System.out.println(kiemTra);
        System.out.println(hoTen);

        System.out.printf("%.4f\n", thuNhap); // in ra 4 so thap phan
        System.out.printf("%.10f", thuNhapCaNhan);// in ra 10 so thap phan

        System.out.println(String.format("%.4f", thuNhap));

        System.out.println(banKinh + " " + dienTich + " " + thuNhap);

    }
}
