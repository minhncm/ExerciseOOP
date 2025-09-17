public class ThiSinhKhoiB extends ThiSinh{
    private String toan227, hoa227, sinh227;

    public ThiSinhKhoiB(String soBaoDanh227, String hoTen227, String diaChi227, String uuTien227,
                        String toan227, String hoa227, String sinh227) {
        super(soBaoDanh227, hoTen227, diaChi227, uuTien227);
        this.toan227 = toan227;
        this.hoa227 = hoa227;
        this.sinh227 = sinh227;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("Khối B - SBD: " + soBaoDanh227 + ", Họ tên: " + hoTen227 +
                ", Địa chỉ: " + diaChi227 + ", Ưu tiên: " + uuTien227 +
                ", Môn thi: Toán=" + toan227 + ", Hóa=" + hoa227 + ", Sinh=" + sinh227);
    }
}
