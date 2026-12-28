package b10;

public class SinhVien {
    private String maSV;
    private String hoTen;
    private int tuoi;
    private float diemTB;

    SinhVien(){
        this.maSV = "501260646";
        this.hoTen = "NguyenQuangPhuc";
        this.tuoi = 21;
        this.diemTB = 7.8f;
    }
    public SinhVien(String maSV, String hoTen, int tuoi, float diemTB){
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        this.diemTB = diemTB;
    }
    //get set
    public String getMaSV (){
        return maSV;
    }
    public void setMaSV(String maSV){
        this.maSV = maSV;
    }
    public String getHoTen(){
        return hoTen;
    }
    public void setHoTen(String hoTen){
        this.hoTen = hoTen;
    }
    public int getTuoi(){
        
        return tuoi;
    }
    public void setTuoi(int tuoi){
        if (tuoi >= 18 && tuoi <=100) this.tuoi = tuoi;
        else System.out.println("Tuoi khong hop le!");
    }
    public float getDiemTB(){
        return diemTB;
    }
    public void setDiemTB(float diemTB){
        this.diemTB = diemTB;
    }

    public String xepLoaiHocLuc(){
        if (diemTB >= 8.0) {
            return "Gioi";
        } else if (diemTB >= 6.5) {
            return "Kha";
        } else if (diemTB >= 5.0) {
            return "Trung binh";
        } else {
            return "Yeu";
        }
    }
}
