import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QuanLyHocSinh {
    private List<HSHocSinh> danhSach227;

    public QuanLyHocSinh() {
        danhSach227 = new ArrayList<>();
    }

    public void nhap(Scanner sc227) {
        System.out.print("Nhập số lượng học sinh: ");
        int n227 = Integer.parseInt(sc227.nextLine());

        for (int i227 = 0; i227 < n227; i227++) {
            System.out.println("\nNhập thông tin học sinh thứ " + (i227 + 1));

            System.out.print("Họ tên: ");
            String ten227 = sc227.nextLine();

            System.out.print("Ngày sinh (dd/MM/yyyy): ");
            String ngaySinh227 = sc227.nextLine();

            System.out.print("Quê quán: ");
            String que227 = sc227.nextLine();

            System.out.print("Lớp: ");
            String lop227 = sc227.nextLine();

            System.out.print("Khóa học: ");
            String khoa227 = sc227.nextLine();

            System.out.print("Kỳ học: ");
            String ky227 = sc227.nextLine();

            Nguoi nguoi227 = new Nguoi(ten227, ngaySinh227, que227);
            HSHocSinh hs227 = new HSHocSinh(lop227, khoa227, ky227, nguoi227);
            danhSach227.add(hs227);
        }
    }

    public void hienThiTatCa() {
        System.out.println("\n=== Danh sách học sinh ===");
        for (HSHocSinh hs227 : danhSach227) {
            hs227.hienThiThongTin();
            System.out.println("-------------------");
        }
    }

    public void hienThiSinhNam1985ThaiNguyen() {
        System.out.println("\n=== Học sinh sinh năm 1985 và quê Thái Nguyên ===");
        for (HSHocSinh hs227 : danhSach227) {
            if (hs227.getNguoi227().getNgaySinh227().endsWith("1985") &&
                    hs227.getNguoi227().getQueQuan227().equalsIgnoreCase("Thái Nguyên")) {
                hs227.hienThiThongTin();
                System.out.println("-------------------");
            }
        }
    }

    public void hienThiLop10A1() {
        System.out.println("\n=== Học sinh lớp 10A1 ===");
        for (HSHocSinh hs227 : danhSach227) {
            if (hs227.getLop227().equalsIgnoreCase("10A1")) {
                hs227.hienThiThongTin();
                System.out.println("-------------------");
            }
        }
    }
}
