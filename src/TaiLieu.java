public abstract class TaiLieu {
    protected String maTaiLieu227;
    protected String tenNhaXuatBan227;
    protected int soBanPhatHanh227;

    public TaiLieu(String maTaiLieu227, String tenNhaXuatBan227, int soBanPhatHanh227) {
        this.maTaiLieu227 = maTaiLieu227;
        this.tenNhaXuatBan227 = tenNhaXuatBan227;
        this.soBanPhatHanh227 = soBanPhatHanh227;
    }

    public String getMaTaiLieu227() {
        return maTaiLieu227;
    }

    public abstract void hienThiThongTin();
}
