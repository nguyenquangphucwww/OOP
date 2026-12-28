package b11;

public class SanPham {
    private String maSanPham;
    private String tenSanPham;
    private double donGia;
    private int soLuongTonKho;

    // constructor
    public SanPham(String maSanPham, String tenSanPham,
            double donGia, int soLuongTonKho) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        setDonGia(donGia);
        setSoLuongTonKho(soLuongTonKho);
    }
    //get set
    public String getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(String maSanPham) {
        this.maSanPham = maSanPham;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia > 0) {
            this.donGia = donGia;
        } else {
            System.out.println("Don gia phai lon hon 0!");
        }
    }

    public int getSoLuongTonKho() {
        return soLuongTonKho;
    }

    public void setSoLuongTonKho(int soLuongTonKho) {
        if (soLuongTonKho >= 0) {
            this.soLuongTonKho = soLuongTonKho;
        } else {
            System.out.println("So luong ton kho khong duoc am!");
        }
    }

    public double tinhTongGiaTriTonKho() {
        return donGia * soLuongTonKho;
    }

    public void banHang(int soLuongBan) {
        if (soLuongBan <= 0) {
            System.out.println("So luong ban phai lon hon 0!");
        } else if (soLuongBan <= soLuongTonKho) {
            soLuongTonKho -= soLuongBan;
            System.out.println("Ban hang thanh cong!");
            System.out.println("So luong ton kho con lai: "
                    + soLuongTonKho);
        } else {
            System.out.println("Khong du hang trong kho!");
        }
    }

    public void hienThiThongTin() {
        System.out.println("Ma san pham: " + maSanPham);
        System.out.println("Ten san pham: " + tenSanPham);
        System.out.println("Don gia: " + donGia);
        System.out.println("So luong ton kho: " + soLuongTonKho);
        System.out.println("Tong gia tri ton kho: "
                + tinhTongGiaTriTonKho());
    }
}
