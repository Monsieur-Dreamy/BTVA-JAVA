import java.util.Scanner;
public class B2 {
    public static void main(String[] args) {
        Scanner point = new Scanner(System.in);
        System.out.print("nhap diem: ");
        int i = point.nextInt();
        if (i == 0) {
            Scanner sc = new Scanner(System.in);
            System.out.print("nhap so nguyen N: ");
            int N = sc.nextInt();
            if (N > 0) {
                System.out.print("N là so nguyen");
            } else {
                System.out.print("N khong phai so nguyen");
            }
        }
        else if (i == 1) {
            Scanner H = new Scanner(System.in);
            System.out.print("chieu dai: ");
            int h = H.nextInt();
            Scanner R = new Scanner(System.in);
            System.out.print("chieu r: ");
            int r = R.nextInt();
            if (r != h){
                System.out.print("la hinh vuong");
            }
            else {
                System.out.print("la hinh chu nhat");
            }
        }
        else if (i == 2){
            Scanner sc = new Scanner(System.in);
            System.out.print("nhap so nguyen N: ");
            int N = sc.nextInt();
            int ketQua = N % 2 ;
            if(ketQua == 0){
                System.out.print("la so chan");
            } else {
                System.out.print("la so le");
            }
        } else if (i == 3) {
            Scanner a = new Scanner(System.in);
            System.out.print("nhap so nguyen B: ");
            int A = a.nextInt();
            Scanner b = new Scanner(System.in);
            System.out.print("nhap so nguyen B: ");
            int B = b.nextInt();
            if (A > B){
                System.out.print("A > B");
            } else if (B > A) {
                System.out.print("B > A");
            }
        } else if (i == 4) {
            Scanner sc = new Scanner(System.in);
            System.out.print("nhap so tu 0 den 10: ");
            int N = sc.nextInt();
            if (0 < N && N > 10) {
                System.out.print("diem so hop ly");
            } else {
                System.out.print("diem so ko hop ly");
            }
        } else if (i == 5) {
            Scanner a = new Scanner(System.in);
            System.out.print("canh A: ");
            int A = a.nextInt();
            Scanner b = new Scanner(System.in);
            System.out.print("canh B: ");
            int B = b.nextInt();
            Scanner c = new Scanner(System.in);
            System.out.print("canh C: ");
            int C = c.nextInt();
            if (A > C && B > C || C > A && B > A || A > B && C > B) {
                System.out.print("do dai 3 canh la 1 hinh tam giac");
            }
            else {
                System.out.print("ko phai hinh tam giac");
            }
        } else if (i == 6) {
            Scanner a = new Scanner(System.in);
            System.out.print("canh A: ");
            int A = a.nextInt();
            Scanner b = new Scanner(System.in);
            System.out.print("canh B: ");
            int B = b.nextInt();
            Scanner c = new Scanner(System.in);
            System.out.print("canh C: ");
            int C = c.nextInt();
            int tong = A + B + C;
            if (tong == 180 ){
                System.out.print("la do lon 3 goc");
            }
            else {
                System.out.print("ko phai do lon 3 goc");
            }
        } else if (i == 7) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Nhap mot so thuc: ");
            double a = sc.nextDouble();
            if (a == (int) a) {
                System.out.println(a + " la so nguyen.");
            } else {
                System.out.println(a + " khong phai la so nguyen.");
            }
        } else if (i == 8) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Nhap mot so nguyen duong N: ");
            int N = scanner.nextInt();
            if (N > 0) {
                double sqrtN = Math.sqrt(N);
                int sqrtInt = (int) sqrtN;
                if (N == sqrtInt * sqrtInt) {
                    System.out.print(N + " la so chinh phuong.");
                } else {
                    System.out.print(N + " khong phai la so chinh phuong.");
                }
            } else {
                System.out.print("Vui long nhap mot so nguyen duong (N > 0)!");
            }
        } else if (i == 9) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Nhap so nguyen duong a: ");
            int a = scanner.nextInt();
            System.out.print("Nhap so nguyen duong b: ");
            int b = scanner.nextInt();
            System.out.print("Nhap so nguyen duong c: ");
            int c = scanner.nextInt();

            if (a > 0 && b > 0 && c > 0) {
                boolean laUocCuaA = (a % b == 0); // b là ước của a nếu a chia hết cho b
                boolean laBoiCuaC = (b % c == 0); // b là bội của c nếu b chia hết cho c

                if (laUocCuaA && laBoiCuaC) {
                    System.out.println(b + " dong thoi la uoc cua " + a + " va boi cua " + c);
                } else {
                    System.out.println(b + " khong dong thoi la uoc cua " + a + " va boi cua " + c);
                }
            } else {
                System.out.println("Vui long nhap cac so nguyen duong (lon hon 0)!");
            }
        } else if (i == 10) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Nhap mot ky tu: ");
            char ch = scanner.next().charAt(0);

            if (ch >= 'a' && ch <= 'z') {
                System.out.println(ch + " la chu cai in thuong.");
            } else {
                System.out.println(ch + " khong phai la chu cai in thuong.");
            }
        } else if (i == 11) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Nhap mot ky tu: ");
            char ch = scanner.next().charAt(0);

            if (ch >= 'A' && ch <= 'Z') {
                System.out.println(ch + " la chu cai in hoa.");
            } else {
                System.out.println(ch + " khong phai la chu cai in hoa.");
            }
        } else if (i == 12) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Nhap chuoi a: ");
            String a = scanner.nextLine();
            System.out.print("Nhap chuoi b: ");
            String b = scanner.nextLine();

            if (a.equals(b)) {
                System.out.println("Hai chuoi " + a + " va " + b + " giong nhau.");
            } else {
                System.out.println("Hai chuoi " + a + " va " + b + " khong giong nhau.");
            }
        } else if (i == 13) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Nhap chuoi a: ");
            String a = scanner.nextLine();
            System.out.print("Nhap chuoi b: ");
            String b = scanner.nextLine();

            if (a.length() > b.length()) {
                System.out.println("Chuoi dai hon la: " + a);
            } else if (b.length() > a.length()) {
                System.out.println("Chuoi dai hon la: " + b);
            } else {
                System.out.println("Hai chuoi dai bang nhau, in ra a: " + a);
            }        } else if (i == 14) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Nhap gio h (0-23): ");
            int h = scanner.nextInt();
            System.out.print("Nhap phut m (0-59): ");
            int m = scanner.nextInt();

            if (h >= 0 && h < 24 && m >= 0 && m < 60) {
                m = m + 1; // Thêm 1 phút
                if (m == 60) {
                    m = 0; // Đặt lại phút về 0
                    h = (h + 1) % 24; // Tăng giờ, quay về 0 nếu vượt 23
                }
                System.out.printf("Thoi gian sau 1 phut: %02d:%02d%n", h, m);
            } else {
                System.out.println("Gio phai tu 0-23, phut phai tu 0-59!");
            }
        }
    }
}