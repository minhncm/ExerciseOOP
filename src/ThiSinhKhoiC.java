public class ThiSinhKhoiC extends ThiSinh{
    private String van227, su227, dia227;

    public ThiSinhKhoiC(String soBaoDanh227, String hoTen227, String diaChi227, String uuTien227,
                        String van227, String su227, String dia227) {
        super(soBaoDanh227, hoTen227, diaChi227, uuTien227);
        this.van227 = van227;
        this.su227 = su227;
        this.dia227 = dia227;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("Khối C - SBD: " + soBaoDanh227 + ", Họ tên: " + hoTen227 +
                ", Địa chỉ: " + diaChi227 + ", Ưu tiên: " + uuTien227 +
                ", Môn thi: Văn=" + van227 + ", Sử=" + su227 + ", Địa=" + dia227);
    }
}
