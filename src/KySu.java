public class KySu extends CanBo{
    private String nganhDaoTao227;

    public KySu(String hoTen227, String ngaySinh227, String gioiTinh227, String diaChi227, String nganhDaoTao227) {
        super(hoTen227, ngaySinh227, gioiTinh227, diaChi227);
        this.nganhDaoTao227 = nganhDaoTao227;
    }

    public String getNganhDaoTao227() { return nganhDaoTao227; }
    public void setNganhDaoTao227(String nganhDaoTao227) { this.nganhDaoTao227 = nganhDaoTao227; }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Ngành đào tạo: " + nganhDaoTao227);
    }
}
