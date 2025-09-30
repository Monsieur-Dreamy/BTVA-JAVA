import java.util.Scanner;
public class B1 {
    public static void main(String[] args) {
        Scanner point = new Scanner(System.in);
        System.out.print("nhap diem: ");
        int i = point.nextInt();
        if (i == 0){


            Scanner sc = new Scanner(System.in);
            System.out.print("nhap so nguyen a: ");
            int a = sc.nextInt();
            System.out.print("Nhap so nguyen b: ");
            int b = sc.nextInt();
            int tong = a + b;
            int tich = a * b;
            int thuong = a / b;
            int hieu =  a - b;
            System.out.println("tong: " + tong);
            System.out.println("thuong: " + thuong);
            System.out.println("tich: " + tich);
            System.out.println("hieu: " +hieu);
        } else if (i == 1) {
            Scanner sc = new Scanner(System.in);
            System.out.println("nhap vao  ban kinh: ");
            double r = sc.nextDouble();
            double pi = Math.PI;
            double chuVi = 2 * pi * r;
            double dienTich = pi * r * r;
            System.out.println("chu vi: " + chuVi);
            System.out.println("dien tich: " + dienTich);
        }
        else if (i == 2) {
            Scanner sc = new Scanner(System.in);
            System.out.print("nhap vao chieu dai: ");
            double h = sc.nextDouble();
            System.out.print("nhap cao chieu rong: ");
            double r = sc.nextDouble();
            double chuVi = 2 * (h + r);
            double dienTich = h * r;
            System.out.println("chu vi :" + chuVi);
            System.out.println("dien tich: " + dienTich);
        }
        else if (i == 3) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Nhap canh a: ");
            double a = sc.nextDouble();
            System.out.print("Nhap canh b: ");
            double b = sc.nextDouble();
            System.out.print("Nhap canh c: ");
            double c = sc.nextDouble();
            if (a > 0 && b > 0 && c > 0 && (a + b > c) && (b + c > a) && (a + c > b)) {
                double chuVi = a + b + c;
                double p = chuVi / 2;
                double dienTich = Math.sqrt(p * (p - a) * (p - b) * (p - c));
                System.out.println("Chu vi tam giac: " + chuVi);
                System.out.println("Dien tich tam giac: " + dienTich);
            }
            else {
                System.out.println("Ba canh nhap vao khong tao thanh mot tam giac hop le!");
            }
        }
        else if (i == 4) {
            Scanner sc = new Scanner(System.in);
            System.out.print("do tuoi: ");
            int t = sc.nextInt();
            int namSinh = 2023 - i;
            System.out.println("sinh nam: " + namSinh);
        }
        else if (i ==  5) {
            Scanner sc = new Scanner(System.in);
            System.out.print("nhap so nguyen N: ");
            int N = sc.nextInt();
            System.out.print("nhap so bi chia: ");
            int M = sc.nextInt();
            int absN = Math.abs(N);
            int soDU = absN % M;
            System.out.println("Dap an: " + soDU);
        }
        else if (i == 6) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Nhap so nguyen N: ");
            int N = sc.nextInt();
            if (N > 9 || N < -9) {
                int temp = N / 10;
                int chuSoGanCuoi = temp % 10;
                System.out.println("Chu so gan cuoi cua " + N + " la: " + chuSoGanCuoi);
            } else {
                System.out.println("N phai co it nhat 2 chu so (lon hon 9 hoac nho hon -9).");
            }
        }
        else if (i == 7) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Nhap ten: ");
            String N = sc.nextLine();
            int doDaiTen = N.length();
            System.out.println("do dai ten" +doDaiTen);
        }
        else if (i == 8) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Nhap so nguyen a: ");
            int a = sc.nextInt();
            System.out.print("Nhap so nguyen b: ");
            int b = sc.nextInt();
            if (b != 0) {
                double ketQua = (double) a / b;
                System.out.println(a + " / " + b + " = " + ketQua);
            } else {
                System.out.println("b phai khac 0!");
            }
        }
        else if (i == 9) {
            Scanner sc = new Scanner(System.in);
            System.out.print("chon mot ky tu tu a den y: ");
            char ch = sc.next().charAt(0);
            char ketQua = (char) (ch + 1);
            System.out.println("ket qua: " + ketQua);
        }
        else if (i == 10) {
            Scanner A = new Scanner(System.in);
            System.out.print("Nhap so nguyen a: ");
            int a = A.nextInt();

            Scanner B = new Scanner(System.in);
            System.out.print("Nhap so nguyen b: ");
            int b = B.nextInt();

            Scanner C = new Scanner(System.in);
            int c = C.nextInt();
            c = a;
            a = b;
            b = c;
            System.out.println("a: " +a);
            System.out.println("b: " +b);
        } else if (i == 11) {
            Scanner A = new Scanner(System.in);
            System.out.print("Nhap so nguyen a: ");
            int a = A.nextInt();

            Scanner B = new Scanner(System.in);
            System.out.print("Nhap so nguyen b: ");
            int b = B.nextInt();
            a = a + b;
            b = a - b;
            a = a - b;
            System.out.println("a: " +a);
            System.out.println("b: " +b);
        }
    }
}