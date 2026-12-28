package bai2;

import java.util.Scanner;
import java.util.ArrayList;

public class bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> ds = new ArrayList<>();
        System.out.print("Nhap vao n: ");
        int n = sc.nextInt();
        double tong = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap so thu" + i + 1 + ": ");
            double x = sc.nextInt();
            tong =tong + i;
            ds.add(x);
        }
        double tbcong = tong / ds.size();
        System.out.println("Diem trung binh cua toi: " + tbcong);
        sc.close();
    }

}