import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TuyenSinh {
    private List<ThiSinh> danhSach227 = new ArrayList<>();
    private Scanner sc227 = new Scanner(System.in);

    public void nhapThiSinh() {
        System.out.println("Chọn khối (A=1, B=2, C=3): ");
        int chon227 = Integer.parseInt(sc227.nextLine());

        System.out.print("Số báo danh: ");
        String sbd227 = sc227.nextLine();
        System.out.print("Họ tên: ");
        String ten227 = sc227.nextLine();
        System.out.print("Địa chỉ: ");
        String dc227 = sc227.nextLine();
        System.out.print("Ưu tiên: ");
        String ut227 = sc227.nextLine();

        switch (chon227) {
            case 1 -> {
                System.out.print("Điểm Toán: ");
                String toan227 = sc227.nextLine();
                System.out.print("Điểm Lý: ");
                String ly227 = sc227.nextLine();
                System.out.print("Điểm Hóa: ");
                String hoa227 = sc227.nextLine();
                danhSach227.add(new ThiSinhKhoiA(sbd227, ten227, dc227, ut227, toan227, ly227, hoa227));
            }
            case 2 -> {
                System.out.print("Điểm Toán: ");
                String toan227 = sc227.nextLine();
                System.out.print("Điểm Hóa: ");
                String hoa227 = sc227.nextLine();
                System.out.print("Điểm Sinh: ");
                String sinh227 = sc227.nextLine();
                danhSach227.add(new ThiSinhKhoiB(sbd227, ten227, dc227, ut227, toan227, hoa227, sinh227));
            }
            case 3 -> {
                System.out.print("Điểm Văn: ");
                String van227 = sc227.nextLine();
                System.out.print("Điểm Sử: ");
                String su227 = sc227.nextLine();
                System.out.print("Điểm Địa: ");
                String dia227 = sc227.nextLine();
                danhSach227.add(new ThiSinhKhoiC(sbd227, ten227, dc227, ut227, van227, su227, dia227));
            }
            default -> System.out.println("Lựa chọn không hợp lệ!");
        }
    }

    public void hienThiTatCa() {
        for (ThiSinh ts227 : danhSach227) {
            ts227.hienThiThongTin();
        }
    }

    public void timKiemTheoSBD(String sbd227) {
        for (ThiSinh ts227 : danhSach227) {
            if (ts227.getSoBaoDanh227().equalsIgnoreCase(sbd227)) {
                ts227.hienThiThongTin();
                return;
            }
        }
        System.out.println("Không tìm thấy thí sinh có SBD: " + sbd227);
    }
}
