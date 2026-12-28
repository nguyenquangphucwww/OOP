package bai4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class bai4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> danhSach = new ArrayList<>();

        System.out.print("Nhập số lượng phần tử: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Nhập số nguyên thứ " + (i + 1) + ": ");
            int so = sc.nextInt();
            danhSach.add(so);
        }

        Collections.sort(danhSach);
        System.out.println("Danh sách tăng dần: " + danhSach);

        Collections.sort(danhSach, Collections.reverseOrder());
        System.out.println("Danh sách giảm dần: " + danhSach);

        sc.close();
    }
}