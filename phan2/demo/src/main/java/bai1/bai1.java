package bai1;

import java.util.Scanner;
import java.util.ArrayList;

public class bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> ds = new ArrayList<>();
        System.out.print("Nhap n: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++){
            System.out.print("Nhap so thu" + i+ 1 + ": ");
            int x = sc.nextInt();
            ds.add(x);
        }
        System.out.println("Danh sach vua nhap: " + ds);
        System.out.println("So luong phan tu: " + ds.size());
        sc.close();

    }
}
