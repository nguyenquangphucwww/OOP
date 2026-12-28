package b5;
import java.util.Scanner;
public class HCN {
    Scanner sc = new Scanner(System.in);
    int Dai;
    int Rong;

    HCN() {
        this.Dai = 0;
        this.Rong = 0;
    }
    public HCN (int Dai, int Rong){
        this.Dai = Dai;
        this.Rong = Rong;
    }
    public void nhap_hcn(){
        System.out.println("Nhap vao chieu dai");
        this.Dai = sc.nextInt();
        System.out.println("Nhap vao chieu rong");
        this.Rong = sc.nextInt();
    }
    public int dien_tich(){
        return Dai * Rong;
    }
    public void isSquare(){
        if (Dai == Rong) {
            System.out.println("Ban vua nhap hinh vuong");
        }
        else System.out.println("Ban vua nhap hinh chu nhat");
    }
}
