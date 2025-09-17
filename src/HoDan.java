import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HoDan {
    private int soThanhVien227;
    private String soNha227;
    private List<Nguoi> thanhVien227;

    public HoDan(int soThanhVien227, String soNha227) {
        this.soThanhVien227 = soThanhVien227;
        this.soNha227 = soNha227;
        this.thanhVien227 = new ArrayList<>();
    }

    public void nhapThanhVien227(Scanner sc227) {
        for (int i227 = 0; i227 < soThanhVien227; i227++) {
            System.out.println("Nhập thông tin thành viên " + (i227 + 1));
            System.out.print("Họ tên: ");
            String ten227 = sc227.nextLine();
            System.out.print("Ngày sinh (dd/MM/yyyy): ");
            String ngay227 = sc227.nextLine();
            System.out.print("Nghề nghiệp: ");
            String nghe227 = sc227.nextLine();
            thanhVien227.add(new Nguoi(ten227, ngay227, nghe227));
        }
    }

    public void hienThiThongTin227() {
        System.out.println("\nHộ dân số nhà: " + soNha227 + ", Số thành viên: " + soThanhVien227);
        for (Nguoi n227 : thanhVien227) {
            n227.hienThiThongTin();
        }
    }

    public boolean coNguoi80Tuoi227() {
        for (Nguoi n227 : thanhVien227) {
            if (n227.getTuoi227() >= 80) {
                return true;
            }
        }
        return false;
    }
}
