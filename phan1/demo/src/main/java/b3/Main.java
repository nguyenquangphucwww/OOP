package b3;
import java.util.Scanner;
public class Main {
    public static void main(String[]arg){
        Scanner sc = new Scanner(System.in);
        PhepTinh tinh = new PhepTinh(0, 0);
        System.out.print("Nhap x: ");
        int x = sc.nextInt();
        System.out.print("Nhap y: ");
        int y = sc.nextInt();
        System.out.println("Tong xy la: " + tinh.tinhTong());
        sc.close();
    }
}