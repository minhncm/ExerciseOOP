import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc227 = new Scanner(System.in);
        System.out.print("Nhập số hộ dân: ");
        int n227 = sc227.nextInt();
        BienLai[] danhSach227 = new BienLai[n227];

        for (int i227 = 0; i227 < n227; i227++) {
            System.out.println("Nhập thông tin hộ dân thứ " + (i227 + 1) + ":");
            danhSach227[i227] = new BienLai();
            danhSach227[i227].nhapBienLai();
        }

        System.out.println("\n===== DANH SÁCH BIÊN LAI ĐIỆN =====");
        for (int i227 = 0; i227 < n227; i227++) {
            danhSach227[i227].hienThiBienLai();
        }
    }
}