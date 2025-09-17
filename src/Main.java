import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        QuanLySach ql227 = new QuanLySach();
        Scanner sc227 = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Nhập tài liệu");
            System.out.println("2. Tìm theo loại");
            System.out.println("3. Tìm theo mã");
            System.out.println("4. Thoát");
            System.out.print("Chọn: ");
            int chon227 = Integer.parseInt(sc227.nextLine());

            switch (chon227) {
                case 1 -> ql227.nhapTaiLieu();
                case 2 -> {
                    System.out.print("Nhập loại (sach/tapchi/bao): ");
                    String loai227 = sc227.nextLine();
                    ql227.timTheoLoai(loai227);
                }
                case 3 -> {
                    System.out.print("Nhập mã tài liệu: ");
                    String ma227 = sc227.nextLine();
                    ql227.timTheoMa(ma227);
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