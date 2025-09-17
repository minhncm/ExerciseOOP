import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QuanLySach {
    private List<TaiLieu> danhSachTaiLieu227 = new ArrayList<>();
    private Scanner sc227 = new Scanner(System.in);

    // Nhập thông tin tài liệu
    public void nhapTaiLieu() {
        System.out.println("Chọn loại tài liệu (1: Sách, 2: Tạp chí, 3: Báo): ");
        int loai227 = Integer.parseInt(sc227.nextLine());

        System.out.print("Nhập mã tài liệu: ");
        String ma227 = sc227.nextLine();
        System.out.print("Nhập tên NXB: ");
        String nxb227 = sc227.nextLine();
        System.out.print("Nhập số bản phát hành: ");
        int soBan227 = Integer.parseInt(sc227.nextLine());

        switch (loai227) {
            case 1 -> {
                System.out.print("Nhập tên tác giả: ");
                String tacGia227 = sc227.nextLine();
                System.out.print("Nhập số trang: ");
                int soTrang227 = Integer.parseInt(sc227.nextLine());
                danhSachTaiLieu227.add(new Sach(ma227, nxb227, soBan227, tacGia227, soTrang227));
            }
            case 2 -> {
                System.out.print("Nhập số phát hành: ");
                int soPh227 = Integer.parseInt(sc227.nextLine());
                System.out.print("Nhập tháng phát hành: ");
                int thangPh227 = Integer.parseInt(sc227.nextLine());
                danhSachTaiLieu227.add(new TapChi(ma227, nxb227, soBan227, soPh227, thangPh227));
            }
            case 3 -> {
                System.out.print("Nhập ngày phát hành: ");
                String ngay227 = sc227.nextLine();
                danhSachTaiLieu227.add(new Bao(ma227, nxb227, soBan227, ngay227));
            }
            default -> System.out.println("Loại tài liệu không hợp lệ!");
        }
    }

    public void timTheoLoai (String loai227){
        for (TaiLieu tl227 : danhSachTaiLieu227) {
            if ((loai227.equalsIgnoreCase("sach") && tl227 instanceof Sach) ||
                    (loai227.equalsIgnoreCase("tapchi") && tl227 instanceof TapChi) ||
                    (loai227.equalsIgnoreCase("bao") && tl227 instanceof Bao)) {
                tl227.hienThiThongTin();
            }
        }
    }

    // Tìm kiếm theo mã
    public void timTheoMa (String ma227){
        for (TaiLieu tl227 : danhSachTaiLieu227) {
            if (tl227.getMaTaiLieu227().equalsIgnoreCase(ma227)) {
                tl227.hienThiThongTin();
                return;
            }
        }
        System.out.println("Không tìm thấy tài liệu có mã: " + ma227);
    }
}
