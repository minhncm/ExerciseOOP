import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QuanLyCBGV {
    private List<CBGV> danhSach227;

    public QuanLyCBGV() {
        danhSach227 = new ArrayList<>();
    }

    public void nhap(Scanner sc227) {
        System.out.print("Nhập số lượng cán bộ giáo viên: ");
        int n227 = Integer.parseInt(sc227.nextLine());

        for (int i227 = 0; i227 < n227; i227++) {
            System.out.println("\nNhập thông tin cán bộ giáo viên thứ " + (i227 + 1));

            System.out.print("Họ tên: ");
            String hoTen227 = sc227.nextLine();

            System.out.print("Ngày sinh (dd/MM/yyyy): ");
            String ngaySinh227 = sc227.nextLine();

            System.out.print("Quê quán: ");
            String queQuan227 = sc227.nextLine();

            System.out.print("Lương cứng: ");
            double luongCung227 = Double.parseDouble(sc227.nextLine());

            System.out.print("Thưởng: ");
            double thuong227 = Double.parseDouble(sc227.nextLine());

            System.out.print("Phạt: ");
            double phat227 = Double.parseDouble(sc227.nextLine());

            Nguoi nguoi227 = new Nguoi(hoTen227, ngaySinh227, queQuan227);
            CBGV cbgv227 = new CBGV(nguoi227, luongCung227, thuong227, phat227);
            danhSach227.add(cbgv227);
        }
    }

    public void hienThiTatCa() {
        System.out.println("\n=== Danh sách cán bộ giáo viên ===");
        for (CBGV cbgv227 : danhSach227) {
            cbgv227.hienThiThongTin();
            System.out.println("-------------------");
        }
    }

    public void hienThiLuongTu8Tr() {
        System.out.println("\n=== Danh sách cán bộ có lương thực lĩnh >= 8,000,000 ===");
        for (CBGV cbgv227 : danhSach227) {
            if (cbgv227.getLuongThucLinh() >= 8000000) {
                cbgv227.hienThiThongTin();
                System.out.println("-------------------");
            }
        }
    }
}
