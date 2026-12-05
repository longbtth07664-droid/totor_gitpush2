public class SanPham {
    private String ma;
    private  String ten;
    private String theloai;
    private float dongia;
    private  int soluong;

    public SanPham(String ma, String ten, String theloai, float dongia, int soluong) {
        this.ma = ma;
        this.ten = ten;
        this.theloai = theloai;
        this.dongia = dongia;
        this.soluong = soluong;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getTheloai() {
        return theloai;
    }

    public void setTheloai(String theloai) {
        this.theloai = theloai;
    }

    public float getDongia() {
        return dongia;
    }

    public void setDongia(float dongia) {
        this.dongia = dongia;
    }

    public int getSoluong() {
        return soluong;
    }

    public void setSoluong(int soluong) {
        this.soluong = soluong;
    }
}
