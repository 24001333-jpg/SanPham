package model;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class CuaHang {
    private final ArrayList<SanPham> dsSanPham = new ArrayList<>();
    private final ArrayList<KhachHang> dsKhachHang = new ArrayList<>();
    private final ArrayList<HoaDon> dsHoaDon = new ArrayList<>();

    public void themSanPham(SanPham sp) { dsSanPham.add(sp); }
    public void themKhachHang(KhachHang kh) { dsKhachHang.add(kh); }
    public void themHoaDon(HoaDon hd) { dsHoaDon.add(hd); }

    public ArrayList<SanPham> getDsSanPham() { return dsSanPham; }
    public ArrayList<KhachHang> getDsKhachHang() { return dsKhachHang; }
    public ArrayList<HoaDon> getDsHoaDon() { return dsHoaDon; }

    // 🔹 Tổng doanh thu theo tháng/năm
    public double tinhDoanhThuThang(int month, int year) {
        double sum = 0;
        for (HoaDon hd : dsHoaDon) {
            LocalDateTime t = (LocalDateTime) hd.getCreatedAt();
            if (t.getMonthValue() == month && t.getYear() == year) {
                sum += hd.tinhTongTien();
            }
        }
        return sum;
    }

    // 🔹 Tổng doanh thu toàn thời gian
    public double tinhTongDoanhThu() {
        double sum = 0;
        for (HoaDon hd : dsHoaDon) sum += hd.tinhTongTien();
        return sum;
    }

    public void themHoaDon(sanpham.view.HoaDon hd) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

