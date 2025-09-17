import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc227 = new Scanner(System.in);
        KhuPho kp227 = new KhuPho();

        kp227.nhapHoDan227(sc227);

        System.out.println("\n=== Thông tin các hộ dân ===");
        kp227.hienThiThongTin227();

        kp227.hienThiNguoi80Tuoi227();
    }
}