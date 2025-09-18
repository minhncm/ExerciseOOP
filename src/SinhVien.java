public class SinhVien {
    private String hoTen227;
    private String msv227;
    private String ngaySinh227;
    private String lop227;

    public SinhVien(String hoTen227, String msv227, String ngaySinh227, String lop227) {
        this.hoTen227 = hoTen227;
        this.msv227 = msv227;
        this.ngaySinh227 = ngaySinh227;
        this.lop227 = lop227;
    }

    public void hienThiThongTin() {
        System.out.println("Họ tên: " + hoTen227 + ", MSV: " + msv227 +
                ", Ngày sinh: " + ngaySinh227 + ", Lớp: " + lop227);
    }
}
