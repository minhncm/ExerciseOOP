public class HSHocSinh {
    private String lop227;
    private String khoaHoc227;
    private String kyHoc227;
    private Nguoi nguoi227;

    public HSHocSinh(String lop227, String khoaHoc227, String kyHoc227, Nguoi nguoi227) {
        this.lop227 = lop227;
        this.khoaHoc227 = khoaHoc227;
        this.kyHoc227 = kyHoc227;
        this.nguoi227 = nguoi227;
    }

    public String getLop227() {
        return lop227;
    }

    public Nguoi getNguoi227() {
        return nguoi227;
    }

    public void hienThiThongTin() {
        nguoi227.hienThiThongTin();
        System.out.println("Lớp: " + lop227 + ", Khóa học: " + khoaHoc227 + ", Kỳ học: " + kyHoc227);
    }
}
