import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class KhachSan {
    private List<KhachTro> danhSachKhach227;

    public KhachSan() {
        danhSachKhach227 = new ArrayList<>();
    }

    public void nhap(Scanner sc227) {
        System.out.print("Nhập số lượng khách trọ: ");
        int n227 = Integer.parseInt(sc227.nextLine());

        for (int i227 = 0; i227 < n227; i227++) {
            System.out.println("\nNhập thông tin khách trọ thứ " + (i227 + 1));

            System.out.print("Họ tên: ");
            String ten227 = sc227.nextLine();

            System.out.print("Ngày sinh: ");
            String ngaySinh227 = sc227.nextLine();

            System.out.print("CMND: ");
            String cmnd227 = sc227.nextLine();

            System.out.print("Số ngày trọ: ");
            int soNgay227 = Integer.parseInt(sc227.nextLine());

            System.out.print("Loại phòng: ");
            String loaiPhong227 = sc227.nextLine();

            System.out.print("Giá phòng: ");
            double gia227 = Double.parseDouble(sc227.nextLine());

            Nguoi nguoi227 = new Nguoi(ten227, ngaySinh227, cmnd227);
            KhachTro khach227 = new KhachTro(nguoi227, soNgay227, loaiPhong227, gia227);
            danhSachKhach227.add(khach227);
        }
    }

    public void hienThi() {
        System.out.println("\n=== Danh sách khách trọ ===");
        for (KhachTro k227 : danhSachKhach227) {
            k227.hienThiThongTin();
            System.out.println("-------------------");
        }
    }

    public void xoa(String cmnd227) {
        danhSachKhach227.removeIf(k227 -> k227.getCmnd227().equals(cmnd227));
    }

    public void tinhTien(String cmnd227) {
        for (KhachTro k227 : danhSachKhach227) {
            if (k227.getCmnd227().equals(cmnd227)) {
                System.out.println("Khách có CMND " + cmnd227 + " cần trả: " + k227.tinhTien());
                return;
            }
        }
        System.out.println("Không tìm thấy khách có CMND: " + cmnd227);
    }

}
