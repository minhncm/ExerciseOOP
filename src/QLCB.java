import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QLCB {
    private List<CanBo> danhSach227 = new ArrayList<>();
    private Scanner sc227 = new Scanner(System.in);

    // Nhập thông tin cán bộ
    public void nhapCanBo() {
        System.out.println("Chọn loại cán bộ: 1. Công nhân | 2. Kỹ sư | 3. Nhân viên");
        int chon227 = Integer.parseInt(sc227.nextLine());

        System.out.print("Họ tên: ");
        String hoTen227 = sc227.nextLine();
        System.out.print("Ngày sinh: ");
        String ngaySinh227 = sc227.nextLine();
        System.out.print("Giới tính: ");
        String gioiTinh227 = sc227.nextLine();
        System.out.print("Địa chỉ: ");
        String diaChi227 = sc227.nextLine();

        switch (chon227) {
            case 1:
                System.out.print("Bậc (1-7): ");
                int bac227 = Integer.parseInt(sc227.nextLine());
                danhSach227.add(new CongNhan(hoTen227, ngaySinh227, gioiTinh227, diaChi227, bac227));
                break;
            case 2:
                System.out.print("Ngành đào tạo: ");
                String nganh227 = sc227.nextLine();
                danhSach227.add(new KySu(hoTen227, ngaySinh227, gioiTinh227, diaChi227, nganh227));
                break;
            case 3:
                System.out.print("Công việc: ");
                String congViec227 = sc227.nextLine();
                danhSach227.add(new NhanVien(hoTen227, ngaySinh227, gioiTinh227, diaChi227, congViec227));
                break;
            default:
                System.out.println("Lựa chọn không hợp lệ!");
        }
    }

    // Tìm kiếm theo họ tên
    public List<CanBo> timKiemTheoTen227(String hoTen227) {
        List<CanBo> ketQua227 = new ArrayList<>();
        for (CanBo cb227 : danhSach227) {
            if (cb227.getHoTen227().equalsIgnoreCase(hoTen227)) {
                ketQua227.add(cb227);
            }
        }
        return ketQua227;
    }

    // Hiển thị thông tin cán bộ
    public void hienThiDanhSach227() {
        for (CanBo cb227 : danhSach227) {
            cb227.hienThiThongTin();
            System.out.println("------------------");
        }
    }
}
