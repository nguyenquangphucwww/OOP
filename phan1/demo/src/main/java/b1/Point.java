package b1;
public class Point {
    int x;
    int y;

    public Point() {
        this.x = 0;
        this.y = 0;
    }

    public void khoi_gan(int a, int b) {
        this.x = a;
        this.y = b;
    }

    public void di_chuyen(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    void hien_thi() {
        System.out.print("Toa do: ");
        System.out.print("(x, y) = (" + x + "," + y + ")\n");
    }

}