import java.util.Scanner;
public class B3 {
    public static void main(String[] args){
        Scanner point = new Scanner(System.in);
        System.out.print("nhap diem: ");
        int i = point.nextInt();
        if (i == 0) {
            for (int a = 1; a<= 20; a++) {
                System.out.println("PTIT");
            }
        } else if (i == 1) {
            Scanner a = new Scanner(System.in);
            System.out.println("nhap N: ");
            int N = a.nextInt();
            for (int s = 1; s <= N; s++) {
                System.out.println(s);
            }
        } else if (i == 2) {
            Scanner a = new Scanner(System.in);
            System.out.println("nhap N: ");
            int N = a.nextInt();
            for (int s = 1; s <= N - 1; s++) {
                System.out.println(s);
            }
        }
        else if (i == 3){
            Scanner a = new Scanner(System.in);
            System.out.println("nhap N: ");
            int N = a.nextInt();
            int sum = 0;
            for (int s = 1; s <= N; s += 1) {
                sum += s;
            }
            System.out.println("Tong cac so tu 1 den " + N + " la: " + sum);
        } else if (i == 4) {
            Scanner a = new Scanner(System.in);
            System.out.println("nhap N: ");
            int N = a.nextInt();
            for (int s = 1; s <= N; s += 1) {
                System.out.println(s);
            }
        } else if (i == 5) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Nhập số nguyên dương N: ");
            int N = scanner.nextInt();
                long tong = 0;
                for (int s = 1; s <= N; s++) {
                    tong += s;
                System.out.println("Tổng các số từ 1 đến " + N + " là: " + tong);
            }
        } else if (i == 6) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Nhập số nguyên dương N: ");
            int N = scanner.nextInt();
            do {
                System.out.print("Nhập số nguyên dương N: ");
                N = scanner.nextInt();
                if (N <= 0) {
                    System.out.println("Vui lòng nhập số nguyên dương!");
                }
            } while (N <= 0);
        } else if (i == 7) {
            
        }
    }
}
