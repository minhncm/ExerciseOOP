import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QuanLyTheMuon {
    private List<TheMuon> danhSach227;

    public QuanLyTheMuon() {
        danhSach227 = new ArrayList<>();
    }

    public void nhap(Scanner sc227) {
        System.out.print("Nhập số lượng thẻ mượn: ");
        int n227 = Integer.parseInt(sc227.nextLine());

        for (int i227 = 0; i227 < n227; i227++) {
            System.out.println("\nNhập thông tin thẻ mượn thứ " + (i227 + 1));

            System.out.print("Số phiếu mượn: ");
            String soPhieuMuon227 = sc227.nextLine();

            System.out.print("Ngày mượn (dd/MM/yyyy): ");
            String ngayMuon227 = sc227.nextLine();

            System.out.print("Hạn trả (dd/MM/yyyy): ");
            String hanTra227 = sc227.nextLine();

            System.out.print("Số hiệu sách: ");
            String soHieuSach227 = sc227.nextLine();

            System.out.print("Họ tên sinh viên: ");
            String hoTen227 = sc227.nextLine();

            System.out.print("MSV: ");
            String msv227 = sc227.nextLine();

            System.out.print("Ngày sinh: ");
            String ngaySinh227 = sc227.nextLine();

            System.out.print("Lớp: ");
            String lop227 = sc227.nextLine();

            SinhVien sv227 = new SinhVien(hoTen227, msv227, ngaySinh227, lop227);
            TheMuon tm227 = new TheMuon(soPhieuMuon227, ngayMuon227, hanTra227, soHieuSach227, sv227);
            danhSach227.add(tm227);
        }
    }

    public void hienThiTatCa() {
        System.out.println("\n=== Danh sách thẻ mượn ===");
        for (TheMuon tm227 : danhSach227) {
            tm227.hienThiThongTin();
            System.out.println("-------------------");
        }
    }

    // Hiển thị sinh viên cần trả sách cuối tháng
    public void hienThiPhaiTraCuoiThang() {
        System.out.println("\n=== Danh sách sinh viên cần trả sách vào ngày cuối tháng ===");
        for (TheMuon tm227 : danhSach227) {
            String hanTra227 = tm227.getHanTra();
            if (hanTra227.startsWith("30/") || hanTra227.startsWith("31/")) {
                tm227.hienThiThongTin();
                System.out.println("-------------------");
            }
        }
    }
}
