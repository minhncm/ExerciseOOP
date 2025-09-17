public class Sach extends TaiLieu{
    private String tenTacGia227;
    private int soTrang227;

    public Sach(String maTaiLieu227, String tenNhaXuatBan227, int soBanPhatHanh227,
                String tenTacGia227, int soTrang227) {
        super(maTaiLieu227, tenNhaXuatBan227, soBanPhatHanh227);
        this.tenTacGia227 = tenTacGia227;
        this.soTrang227 = soTrang227;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("Sách - Mã: " + maTaiLieu227 + ", NXB: " + tenNhaXuatBan227 +
                ", Số bản: " + soBanPhatHanh227 + ", Tác giả: " + tenTacGia227 +
                ", Số trang: " + soTrang227);
    }
}
