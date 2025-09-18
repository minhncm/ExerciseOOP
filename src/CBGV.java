public class CBGV {
    private Nguoi thongTinCaNhan227;
    private double luongCung227;
    private double thuong227;
    private double phat227;
    private double luongThucLinh227;

    public CBGV(Nguoi thongTinCaNhan227, double luongCung227, double thuong227, double phat227) {
        this.thongTinCaNhan227 = thongTinCaNhan227;
        this.luongCung227 = luongCung227;
        this.thuong227 = thuong227;
        this.phat227 = phat227;
        this.luongThucLinh227 = tinhLuongThucLinh();
    }

    public double tinhLuongThucLinh() {
        return luongCung227 + thuong227 - phat227;
    }

    public double getLuongThucLinh() {
        return luongThucLinh227;
    }

    public void hienThiThongTin() {
        thongTinCaNhan227.hienThiThongTin();
        System.out.println("Lương cứng: " + luongCung227 + ", Thưởng: " + thuong227 + ", Phạt: " + phat227
                + ", Lương thực lĩnh: " + luongThucLinh227);
    }
}
