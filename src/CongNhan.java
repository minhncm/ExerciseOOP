public class CongNhan extends CanBo{
    private int bac227;

    public CongNhan(String hoTen227, String ngaySinh227, String gioiTinh227, String diaChi227, int bac227) {
        super(hoTen227, ngaySinh227, gioiTinh227, diaChi227);
        this.bac227 = bac227;
    }

    public int getBac227() { return bac227; }
    public void setBac227(int bac227) { this.bac227 = bac227; }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Bậc công nhân: " + bac227 + "/7");
    }

}
