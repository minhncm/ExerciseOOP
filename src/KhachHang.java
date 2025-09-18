import java.util.Scanner;

public class KhachHang {
    private String hoTen227;
    private String soNha227;
    private String maCongTo227;

    public void nhapThongTin() {
        Scanner sc227 = new Scanner(System.in);
        System.out.print("Nhập họ tên chủ hộ: ");
        hoTen227 = sc227.nextLine();
        System.out.print("Nhập số nhà: ");
        soNha227 = sc227.nextLine();
        System.out.print("Nhập mã công tơ: ");
        maCongTo227 = sc227.nextLine();
    }

    public void hienThiThongTin() {
        System.out.println("Họ tên chủ hộ: " + hoTen227);
        System.out.println("Số nhà: " + soNha227);
        System.out.println("Mã công tơ: " + maCongTo227);
    }
}
