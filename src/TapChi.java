public class TapChi extends TaiLieu{
    private int soPhatHanh227;
    private int thangPhatHanh227;

    public TapChi(String maTaiLieu227, String tenNhaXuatBan227, int soBanPhatHanh227,
                  int soPhatHanh227, int thangPhatHanh227) {
        super(maTaiLieu227, tenNhaXuatBan227, soBanPhatHanh227);
        this.soPhatHanh227 = soPhatHanh227;
        this.thangPhatHanh227 = thangPhatHanh227;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("Tạp chí - Mã: " + maTaiLieu227 + ", NXB: " + tenNhaXuatBan227 +
                ", Số bản: " + soBanPhatHanh227 + ", Số phát hành: " + soPhatHanh227 +
                ", Tháng phát hành: " + thangPhatHanh227);
    }
}
