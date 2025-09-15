public class CanBo {
    private String hoTen227;
    private String ngaySinh227;
    private String gioiTinh227;
    private String diaChi227;

    public CanBo() {}

    public CanBo(String hoTen227, String ngaySinh227, String gioiTinh227, String diaChi227) {
        this.hoTen227 = hoTen227;
        this.ngaySinh227 = ngaySinh227;
        this.gioiTinh227 = gioiTinh227;
        this.diaChi227 = diaChi227;
    }

    public String getHoTen227() { return hoTen227; }
    public void setHoTen227(String hoTen227) { this.hoTen227 = hoTen227; }

    public String getNgaySinh227() { return ngaySinh227; }
    public void setNgaySinh227(String ngaySinh227) { this.ngaySinh227 = ngaySinh227; }

    public String getGioiTinh227() { return gioiTinh227; }
    public void setGioiTinh227(String gioiTinh227) { this.gioiTinh227 = gioiTinh227; }

    public String getDiaChi227() { return diaChi227; }
    public void setDiaChi227(String diaChi227) { this.diaChi227 = diaChi227; }

    public void hienThiThongTin() {
        System.out.println("Họ tên: " + hoTen227);
        System.out.println("Ngày sinh: " + ngaySinh227);
        System.out.println("Giới tính: " + gioiTinh227);
        System.out.println("Địa chỉ: " + diaChi227);
    }
}
