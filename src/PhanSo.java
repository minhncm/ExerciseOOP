public class PhanSo {
    private int tuSo227;
    private int mauSo227;

    public PhanSo() {
        this.tuSo227 = 0;
        this.mauSo227 = 1;
    }

    public PhanSo(int tuSo227, int mauSo227) {
        if (mauSo227 == 0) {
            throw new IllegalArgumentException("Mẫu số không được bằng 0");
        }
        this.tuSo227 = tuSo227;
        this.mauSo227 = mauSo227;
        rutGon227();
    }

    public int getTuSo227() {
        return tuSo227;
    }

    public int getMauSo227() {
        return mauSo227;
    }

    public static int ucln227(int a227, int b227) {
        a227 = Math.abs(a227);
        b227 = Math.abs(b227);
        while (b227 != 0) {
            int temp227 = b227;
            b227 = a227 % b227;
            a227 = temp227;
        }
        return a227;
    }

    public boolean laToiGian227() {
        return ucln227(tuSo227, mauSo227) == 1;
    }

    public void rutGon227() {
        int ucln227 = ucln227(tuSo227, mauSo227);
        tuSo227 /= ucln227;
        mauSo227 /= ucln227;
        if (mauSo227 < 0) {
            tuSo227 = -tuSo227;
            mauSo227 = -mauSo227;
        }
    }

    public PhanSo cong227(PhanSo ps227) {
        int tu227 = this.tuSo227 * ps227.mauSo227 + ps227.tuSo227 * this.mauSo227;
        int mau227 = this.mauSo227 * ps227.mauSo227;
        return new PhanSo(tu227, mau227);
    }

    public PhanSo tru227(PhanSo ps227) {
        int tu227 = this.tuSo227 * ps227.mauSo227 - ps227.tuSo227 * this.mauSo227;
        int mau227 = this.mauSo227 * ps227.mauSo227;
        return new PhanSo(tu227, mau227);
    }

    public PhanSo nhan227(PhanSo ps227) {
        int tu227 = this.tuSo227 * ps227.tuSo227;
        int mau227 = this.mauSo227 * ps227.mauSo227;
        return new PhanSo(tu227, mau227);
    }

    public PhanSo chia227(PhanSo ps227) {
        if (ps227.tuSo227 == 0) {
            throw new ArithmeticException("Không thể chia cho 0");
        }
        int tu227 = this.tuSo227 * ps227.mauSo227;
        int mau227 = this.mauSo227 * ps227.tuSo227;
        return new PhanSo(tu227, mau227);
    }
    @Override
    public String toString() {
        return tuSo227 + "/" + mauSo227;
    }
}
