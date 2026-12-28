package b4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ten sinh vien: ");
        String ten = sc.nextLine();

        System.out.print("Nhap diem Toan: ");
        double diemToan = sc.nextDouble();

        System.out.print("Nhap diem Hoa: ");
        double diemHoa = sc.nextDouble();

        Student sv = new Student(ten, diemToan, diemHoa);

        System.out.println("Ten sinh vien: " + sv.ten);
        System.out.printf("Diem trung binh: %.2f%n", sv.tinhDiemTB());

        sc.close();
    }
}
