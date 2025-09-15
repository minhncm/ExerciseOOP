public class NhanVien extends CanBo{
    private String congViec227;

    public NhanVien(String hoTen227, String ngaySinh227, String gioiTinh227, String diaChi227, String congViec227) {
        super(hoTen227, ngaySinh227, gioiTinh227, diaChi227);
        this.congViec227 = congViec227;
    }

    public String getCongViec227() { return congViec227; }
    public void setCongViec227(String congViec227) { this.congViec227 = congViec227; }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Công việc: " + congViec227);
    }
}
