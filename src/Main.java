import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        QLCB ql227 = new QLCB();
        Scanner sc227 = new Scanner(System.in);

        while (true) {
            System.out.println("===== MENU =====");
            System.out.println("1. Nhập cán bộ");
            System.out.println("2. Hiển thị tất cả");
            System.out.println("3. Tìm kiếm theo họ tên");
            System.out.println("4. Thoát");
            System.out.print("Chọn: ");
            int chon227 = Integer.parseInt(sc227.nextLine());

            switch (chon227) {
                case 1:
                    ql227.nhapCanBo();
                    break;
                case 2:
                    ql227.hienThiDanhSach227();
                    break;
                case 3:
                    System.out.print("Nhập tên cần tìm: ");
                    String ten227 = sc227.nextLine();
                    List<CanBo> ketQua227 = ql227.timKiemTheoTen227(ten227);
                    if (ketQua227.isEmpty()) {
                        System.out.println("Không tìm thấy!");
                    } else {
                        for (CanBo cb227 : ketQua227) {
                            cb227.hienThiThongTin();
                            System.out.println("------------------");
                        }
                    }
                    break;
                case 4:
                    System.exit(0);
                default:
                    System.out.println("Chọn sai!");
            }
        }
    }
}