public abstract class ThiSinh {
    protected String soBaoDanh227;
    protected String hoTen227;
    protected String diaChi227;
    protected String uuTien227;

    public ThiSinh(String soBaoDanh227, String hoTen227, String diaChi227, String uuTien227) {
        this.soBaoDanh227 = soBaoDanh227;
        this.hoTen227 = hoTen227;
        this.diaChi227 = diaChi227;
        this.uuTien227 = uuTien227;
    }

    public String getSoBaoDanh227() {
        return soBaoDanh227;
    }

    public abstract void hienThiThongTin();
}
