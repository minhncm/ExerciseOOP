import java.util.Scanner;

public class BienLai {
    private KhachHang khachHang227;
    private int chiSoCu227;
    private int chiSoMoi227;
    private int soTienPhaiTra227;

    public void nhapBienLai() {
        Scanner sc227 = new Scanner(System.in);
        khachHang227 = new KhachHang();
        khachHang227.nhapThongTin();
        System.out.print("Nhập chỉ số cũ: ");
        chiSoCu227 = sc227.nextInt();
        System.out.print("Nhập chỉ số mới: ");
        chiSoMoi227 = sc227.nextInt();
        tinhTien();
    }

    private void tinhTien() {
        soTienPhaiTra227 = (chiSoMoi227 - chiSoCu227) * 750;
    }

    public void hienThiBienLai() {
        khachHang227.hienThiThongTin();
        System.out.println("Chỉ số cũ: " + chiSoCu227);
        System.out.println("Chỉ số mới: " + chiSoMoi227);
        System.out.println("Số tiền phải trả: " + soTienPhaiTra227 + " VND");
        System.out.println("---------------------------");
    }
}
