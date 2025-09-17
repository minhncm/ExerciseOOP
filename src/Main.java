import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TuyenSinh ts227 = new TuyenSinh();
        Scanner sc227 = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Nhập thí sinh");
            System.out.println("2. Hiển thị tất cả thí sinh");
            System.out.println("3. Tìm kiếm theo SBD");
            System.out.println("4. Thoát");
            System.out.print("Chọn: ");
            int chon227 = Integer.parseInt(sc227.nextLine());

            switch (chon227) {
                case 1 -> ts227.nhapThiSinh();
                case 2 -> ts227.hienThiTatCa();
                case 3 -> {
                    System.out.print("Nhập SBD cần tìm: ");
                    String sbd227 = sc227.nextLine();
                    ts227.timKiemTheoSBD(sbd227);
                }
                case 4 -> {
                    System.out.println("Thoát chương trình!");
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}