public class Nguoi {
    private String hoTen227;
    private String ngaySinh227;
    private String cmnd227;

    public Nguoi(String hoTen227, String ngaySinh227, String cmnd227) {
        this.hoTen227 = hoTen227;
        this.ngaySinh227 = ngaySinh227;
        this.cmnd227 = cmnd227;
    }

    public String getCmnd227() {
        return cmnd227;
    }

    public void hienThiThongTin() {
        System.out.println("Họ tên: " + hoTen227 + ", Ngày sinh: " + ngaySinh227 + ", CMND: " + cmnd227);
    }
}
