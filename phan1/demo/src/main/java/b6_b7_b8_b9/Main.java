package b6_b7_b8_b9;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("===== MENU =====");
        System.out.println("1. Bai 7");
        System.out.println("2. Bai 8");
        System.out.println("3. Bai 9");
        System.out.print("Chon bai muon chay (vd: 1=Bai 6): ");


        int chon = sc.nextInt();
        switch (chon) {
            case 1:
                SanPham sp1 = new SanPham();
                SanPham sp2 = new SanPham();
                System.out.println();
                System.out.println("San pham 1");
                sp1.nhap();
                System.out.println("San pham 2");
                sp2.nhap();
                System.out.println();
                sp1.xuat();
                System.out.println();
                sp2.xuat();           
                break;
            
            case 2:
                SanPham spGiamGia = new SanPham("sp1", 100.000, 0.1);
                SanPham sp0GiamGia = new SanPham("sp2", 100.000);
                System.out.println("San pham giam gia");
                spGiamGia.nhap();
                System.out.println("San pham 0 giam gia");
                sp0GiamGia.nhap0GiamGia();
                System.out.println();
                spGiamGia.xuat();
                System.out.println();
                sp0GiamGia.xuat0GiamGia();
            default:
                break;
        }
        sc.close();
    }
}