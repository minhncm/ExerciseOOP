public class KhachTro {
    private Nguoi nguoi227;
    private int soNgayTro227;
    private String loaiPhong227;
    private double giaPhong227;

    public KhachTro(Nguoi nguoi227, int soNgayTro227, String loaiPhong227, double giaPhong227) {
        this.nguoi227 = nguoi227;
        this.soNgayTro227 = soNgayTro227;
        this.loaiPhong227 = loaiPhong227;
        this.giaPhong227 = giaPhong227;
    }

    public String getCmnd227() {
        return nguoi227.getCmnd227();
    }

    public double tinhTien() {
        return soNgayTro227 * giaPhong227;
    }

    public void hienThiThongTin() {
        nguoi227.hienThiThongTin();
        System.out.println("Số ngày trọ: " + soNgayTro227 + ", Loại phòng: " + loaiPhong227 +
                ", Giá phòng: " + giaPhong227);
    }
}
