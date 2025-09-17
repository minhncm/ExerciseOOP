public class Bao extends TaiLieu{
    private String ngayPhatHanh227;

    public Bao(String maTaiLieu227, String tenNhaXuatBan227, int soBanPhatHanh227,
               String ngayPhatHanh227) {
        super(maTaiLieu227, tenNhaXuatBan227, soBanPhatHanh227);
        this.ngayPhatHanh227 = ngayPhatHanh227;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("Báo - Mã: " + maTaiLieu227 + ", NXB: " + tenNhaXuatBan227 +
                ", Số bản: " + soBanPhatHanh227 + ", Ngày phát hành: " + ngayPhatHanh227);
    }
}
