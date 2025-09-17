import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class KhuPho {
    private List<HoDan> danhSachHoDan227;

    public KhuPho() {
        danhSachHoDan227 = new ArrayList<>();
    }

    public void nhapHoDan227(Scanner sc227) {
        System.out.print("Nhập số hộ dân: ");
        int n227 = Integer.parseInt(sc227.nextLine());

        for (int i227 = 0; i227 < n227; i227++) {
            System.out.println("\nNhập thông tin hộ dân thứ " + (i227 + 1));
            System.out.print("Số nhà: ");
            String soNha227 = sc227.nextLine();
            System.out.print("Số thành viên: ");
            int soTV227 = Integer.parseInt(sc227.nextLine());

            HoDan ho227 = new HoDan(soTV227, soNha227);
            ho227.nhapThanhVien227(sc227);
            danhSachHoDan227.add(ho227);
        }
    }

    public void hienThiThongTin227() {
        for (HoDan ho227 : danhSachHoDan227) {
            ho227.hienThiThongTin227();
        }
    }

    public void hienThiNguoi80Tuoi227() {
        System.out.println("\n--- Các hộ có người 80 tuổi trở lên ---");
        for (HoDan ho227 : danhSachHoDan227) {
            if (ho227.coNguoi80Tuoi227()) {
                ho227.hienThiThongTin227();
            }
        }
    }
}
