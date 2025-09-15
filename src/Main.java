public class Main {
    public static void main(String[] args) {
        PhanSo sp1227 = new PhanSo(1, 2);
        PhanSo sp2227 = new PhanSo(3, 4);

        PhanSo spTong227 = sp1227.cong227(sp2227);
        System.out.println(sp1227 + " + " + sp2227 + " = " + spTong227);

        PhanSo spHieu227 = sp1227.tru227(sp2227);
        System.out.println(sp1227 + " - " + sp2227 + " = " + spHieu227);

        PhanSo spTich227 = sp1227.nhan227(sp2227);
        System.out.println(sp1227 + " * " + sp2227 + " = " + spTich227);

        PhanSo spThuong227 = sp1227.chia227(sp2227);
        System.out.println(sp1227 + " / " + sp2227 + " = " + spThuong227);

        System.out.println(sp1227 + " có tối giản? " + (sp1227.laToiGian227() ? "Có" : "Không"));
        System.out.println(sp2227 + " có tối giản? " + (sp2227.laToiGian227() ? "Có" : "Không"));
    }
}