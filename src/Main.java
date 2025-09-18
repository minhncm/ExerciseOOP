import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc227 = new Scanner(System.in);
        QuanLyHocSinh qlhs227 = new QuanLyHocSinh();

        qlhs227.nhap(sc227);

        qlhs227.hienThiTatCa();
        qlhs227.hienThiSinhNam1985ThaiNguyen();
        qlhs227.hienThiLop10A1();
    }
}