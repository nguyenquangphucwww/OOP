package b12;

public class HinhChuNhat {
    private double chieuDai;
    private double chieuRong;

    public HinhChuNhat(double chieuDai, double chieuRong){
        this.chieuDai = chieuDai;
        this.chieuRong = chieuRong;
    }
    public double getChieuDai(){
        return chieuDai;
    }
    public void setChieuDai(double chieuDai){
        this.chieuDai = chieuDai;
    }
    public double setChieuRong(){
        return chieuRong;
    }
    public void setChieuRong(double chieuRong){
        this.chieuRong = chieuRong;
    }

    public double tinhChuVi() {
        return (chieuDai + chieuRong) *2;
    }
    public double tinhDienTich(){
        return chieuDai * chieuRong;
    }
    public void kiemTraHinhVuong(){
        if (chieuDai == chieuRong) System.out.println("Day khong phai hinh chu nhat");
        else System.out.println("Day la hinh chu nhat");
    }
}
