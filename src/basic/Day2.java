package basic;

public class Day2 {

    public static void main(String[] args) {
        int expression = 1;
        switch (expression) {
            case 1:
                System.out.println("Case1)");
                break;
            case 2:
                System.out.println("Case2)");
                break;
            default:
                System.out.println("Default case");
        }
        int n = 100;
        outer:
        for (int i = 1; i <= 10; i++) {
            for (int j = 1; j <= 10; j++) {
                System.out.println(i + " " + j);
                if (j == 10) {
                    break outer;
                }
            }
        }
        boolean dieuKienLap = true;
        while (dieuKienLap) {

        }

    }
}
