package b2;
import java.util.Scanner;
public class Employee {
    Scanner sc = new Scanner(System.in);
    String hoTen;
    String cccd;

    Employee(){
        this.hoTen = "nguyenvana";
        this.cccd = "123546789";
    }
    public Employee(String hoTen, String cccd){
        this.hoTen = hoTen;
        this.cccd = cccd;
    }

    public void nhap(){
        System.out.println("Nhap Ho va Ten: ");
        this.hoTen = sc.nextLine();
        System.out.println("Nhap cccd: ");
        this.cccd = sc.nextLine();
    }
    public void xuat(){
        System.out.println("Ho va Ten: " + hoTen);
        System.out.println("CCCD: " + cccd);
    }
}
