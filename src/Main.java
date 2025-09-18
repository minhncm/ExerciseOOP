import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc227 = new Scanner(System.in);
        KhachSan ks227 = new KhachSan();

        ks227.nhap(sc227);
        ks227.hienThi();

        System.out.print("\nNhập CMND khách cần tính tiền: ");
        String cmndTim227 = sc227.nextLine();
        ks227.tinhTien(cmndTim227);

        System.out.print("\nNhập CMND khách cần xóa: ");
        String cmndXoa227 = sc227.nextLine();
        ks227.xoa(cmndXoa227);

        System.out.println("\n=== Danh sách sau khi xóa ===");
        ks227.hienThi();
    }
}