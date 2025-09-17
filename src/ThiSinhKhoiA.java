public class ThiSinhKhoiA extends ThiSinh{
    private String toan227, ly227, hoa227;

    public ThiSinhKhoiA(String soBaoDanh227, String hoTen227, String diaChi227, String uuTien227,
                        String toan227, String ly227, String hoa227) {
        super(soBaoDanh227, hoTen227, diaChi227, uuTien227);
        this.toan227 = toan227;
        this.ly227 = ly227;
        this.hoa227 = hoa227;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("Khối A - SBD: " + soBaoDanh227 + ", Họ tên: " + hoTen227 +
                ", Địa chỉ: " + diaChi227 + ", Ưu tiên: " + uuTien227 +
                ", Môn thi: Toán=" + toan227 + ", Lý=" + ly227 + ", Hóa=" + hoa227);
    }
}
