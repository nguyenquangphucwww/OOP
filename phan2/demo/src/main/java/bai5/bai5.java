package bai5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class bai5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> danhSach = new ArrayList<>();
        int chon;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhập danh sách họ và tên");
            System.out.println("2. Xuất danh sách vừa nhập");
            System.out.println("3. Xuất danh sách ngẫu nhiên");
            System.out.println("4. Sắp xếp giảm dần và xuất danh sách");
            System.out.println("5. Tìm và xóa họ tên");
            System.out.println("6. Kết thúc");
            System.out.print("Nhập lựa chọn: ");
            chon = sc.nextInt();
            sc.nextLine();

            switch (chon) {
                case 1:
                    System.out.print("Nhập số lượng: ");
                    int n = sc.nextInt();
                    sc.nextLine();

                    for (int i = 0; i < n; i++) {
                        System.out.print("Nhập họ tên thứ " + (i + 1) + ": ");
                        danhSach.add(sc.nextLine());
                    }
                    break;

                case 2:
                    System.out.println("Danh sách vừa nhập:");
                    for (String hoTen : danhSach) {
                        System.out.println(hoTen);
                    }
                    break;

                case 3:
                    Collections.shuffle(danhSach);
                    System.out.println("Danh sách ngẫu nhiên:");
                    for (String hoTen : danhSach) {
                        System.out.println(hoTen);
                    }
                    break;

                case 4:
                    Collections.sort(danhSach, Collections.reverseOrder());
                    System.out.println("Danh sách giảm dần:");
                    for (String hoTen : danhSach) {
                        System.out.println(hoTen);
                    }
                    break;

                case 5:
                    System.out.print("Nhập họ tên cần xóa: ");
                    String ten = sc.nextLine();

                    if (danhSach.remove(ten)) {
                        System.out.println("Đã xóa họ tên.");
                    } else {
                        System.out.println("Không tìm thấy họ tên.");
                    }
                    break;

                case 6:
                    System.out.println("Kết thúc chương trình.");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }
        } while (chon != 6);

        sc.close();
    }
}
