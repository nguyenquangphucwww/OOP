package b4;

public class Student {
    String ten;
    double diemToan;
    double diemHoa;

    public Student(String ten, double diemToan, double diemHoa) {
        this.ten = ten;
        this.diemToan = diemToan;
        this.diemHoa = diemHoa;
    }

    public double tinhDiemTB() {
        return (diemToan + diemHoa) / 2;
    }
}
