import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Nguoi {
    private String hoTen227;
    private String ngaySinh227; // dd/MM/yyyy
    private String ngheNghiep227;

    public Nguoi(String hoTen227, String ngaySinh227, String ngheNghiep227) {
        this.hoTen227 = hoTen227;
        this.ngaySinh227 = ngaySinh227;
        this.ngheNghiep227 = ngheNghiep227;
    }

    public int tinhTuoi227() {
        DateTimeFormatter dtf227 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate ngaySinhDate227 = LocalDate.parse(ngaySinh227, dtf227);
        return LocalDate.now().getYear() - ngaySinhDate227.getYear();
    }

    public void hienThiThongTin() {
        System.out.println("Họ tên: " + hoTen227 + ", Ngày sinh: " + ngaySinh227 +
                ", Nghề nghiệp: " + ngheNghiep227 + ", Tuổi: " + tinhTuoi227());
    }

    public int getTuoi227() {
        return tinhTuoi227();
    }
}
