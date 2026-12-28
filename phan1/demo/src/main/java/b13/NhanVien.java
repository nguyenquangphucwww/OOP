package b13;

public class NhanVien {
    private String maNV;
    private String hoTen;
    private double luongCoBan;
    private int soNgayCong;

    public NhanVien(String maNV, String hoTen, double luongCoBan, int soNgayCong) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.luongCoBan = luongCoBan;
        this.soNgayCong = soNgayCong;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public double getLuongCoBan() {
        return luongCoBan;
    }

    public void setLuongCoBan(double luongCoBan) {
        if (luongCoBan < 0)
            System.out.print("Luong co ban phai lon hon 0");
        else
            this.luongCoBan = luongCoBan;
    }

    public int getSoNgayCong() {
        return soNgayCong;
    }

    public void setSoNgayCong(int soNgayCong) {
        if (soNgayCong < 0 || soNgayCong > 31)
            System.out.print("So ngay cong khong hop le");
        else
            this.soNgayCong = soNgayCong;
    }

    public double tinhLuongThucLinh(){
        return luongCoBan * soNgayCong / 26;
    }

    public void hienThi(){
        System.out.println("Ma NV: " + maNV);
        System.out.println("Ho Ten: " + hoTen);
        System.out.println("Luong co ban: " + luongCoBan);
        System.out.println("So Ngay Cong: " + soNgayCong);
    }
}
