package model;

public class SanPham {
    private String maSP, tenSP, loai;
    private double gia;
    private int soLuong;

    public SanPham(String maSP, String tenSP, String loai, double gia, int soLuong) {
        this.maSP = maSP; this.tenSP = tenSP; this.loai = loai; this.gia = gia; this.soLuong = soLuong;
    }
    public String getMaSP() { return maSP; }
    public String getTenSP() { return tenSP; }
    public String getLoai()  { return loai; }
    public double getGia()   { return gia; }
    public int getSoLuong()  { return soLuong; }

    public void setTenSP(String tenSP) { this.tenSP = tenSP; }
    public void setLoai(String loai) { this.loai = loai; }
    public void setGia(double gia) { this.gia = gia; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }
}
