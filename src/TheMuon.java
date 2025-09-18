public class TheMuon {
    private String soPhieuMuon227;
    private String ngayMuon227;
    private String hanTra227;
    private String soHieuSach227;
    private SinhVien sinhVien227;

    public TheMuon(String soPhieuMuon227, String ngayMuon227, String hanTra227,
                   String soHieuSach227, SinhVien sinhVien227) {
        this.soPhieuMuon227 = soPhieuMuon227;
        this.ngayMuon227 = ngayMuon227;
        this.hanTra227 = hanTra227;
        this.soHieuSach227 = soHieuSach227;
        this.sinhVien227 = sinhVien227;
    }

    public String getHanTra() {
        return hanTra227;
    }

    public void hienThiThongTin() {
        System.out.println("Số phiếu mượn: " + soPhieuMuon227 + ", Ngày mượn: " + ngayMuon227 +
                ", Hạn trả: " + hanTra227 + ", Số hiệu sách: " + soHieuSach227);
        sinhVien227.hienThiThongTin();
    }
}
