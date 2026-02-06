import java.util.Scanner;

public class ChackPosOddDiv {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        do {
            int n = sc.nextInt();
            if (n > 0) {
                if (n % 2 != 0) {
                    if (n % 5 == 0 && n % 7 == 0) {
                        System.out.println("+");
                        System.out.println("odd");
                        System.out.println("div");
                    }
                    else {
                        System.out.println("+");
                        System.out.println("even");
                        System.out.println("notdiv");
                    }

                }
                else {
                    if (n % 5 == 0 && n % 7 == 0) {
                        System.out.println("+");
                        System.out.println("even");
                        System.out.println("div");
                    }
                    else {
                        System.out.println("+");
                        System.out.println("odd");
                        System.out.println("not div");
                    }
                }
            }
            else {
                if (n % 2 != 0) {
                    if (n % 5 == 0 && n % 7 == 0) {
                        System.out.println("-");
                        System.out.println("odd");
                        System.out.println("div");
                    }
                    else {
                        System.out.println("-");
                        System.out.println("even");
                        System.out.println("notdiv");
                    }

                }
                else {
                    if (n % 5 == 0 && n % 7 == 0) {
                        System.out.println("-");
                        System.out.println("even");
                        System.out.println("div");
                    }
                    else {
                        System.out.println("-");
                        System.out.println("even");
                        System.out.println("notdiv");
                    }
                }
            }
        }
        while (true);
    }

}
