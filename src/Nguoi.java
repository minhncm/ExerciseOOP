public class Nguoi {
    private String hoTen227;
    private String ngaySinh227;
    private String queQuan227;

    public Nguoi(String hoTen227, String ngaySinh227, String queQuan227) {
        this.hoTen227 = hoTen227;
        this.ngaySinh227 = ngaySinh227;
        this.queQuan227 = queQuan227;
    }

    public String getNgaySinh227() {
        return ngaySinh227;
    }

    public String getQueQuan227() {
        return queQuan227;
    }

    public void hienThiThongTin() {
        System.out.println("Họ tên: " + hoTen227 + ", Ngày sinh: " + ngaySinh227 + ", Quê quán: " + queQuan227);
    }
}

