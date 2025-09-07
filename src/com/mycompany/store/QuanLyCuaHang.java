// FileName: QuanLyCuaHang.java
package com.mycompany.store;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class QuanLyCuaHang {
    private List<SanPham> danhSachSanPham;
    public QuanLyCuaHang() {
        this.danhSachSanPham = new ArrayList<>();
    }
    public void themSanPham(SanPham sp) {
        this.danhSachSanPham.add(sp);
    }
    public SanPham timSanPham(String maSP) {
        for (SanPham sp : danhSachSanPham) {
            if (sp.getMaSP().equalsIgnoreCase(maSP)) {
                return sp;
            }
        }
        return null;
    }

    public void hienThiSanPham(String tieuChi) {
        if (tieuChi.equalsIgnoreCase("gia")) {
            danhSachSanPham.sort(Comparator.comparingDouble(SanPham::getGia));
        } else if (tieuChi.equalsIgnoreCase("danhmuc")) {
            danhSachSanPham.sort(Comparator.comparing(sp -> sp.getDanhMuc().getTenDM()));
        }
        
        System.out.println("--- DANH SACH SAN PHAM SAP XEP THEO " + tieuChi.toUpperCase() + " ---");
        for (SanPham sp : danhSachSanPham) {
            System.out.println(sp);
        }
    }
    public void tinhGiaTriTonKho() {
        System.out.println("\n--- TONG GIA TRI TON KHO THEO DANH MUC ---");
        Map<DanhMuc, Double> giaTriTheoDanhMuc = danhSachSanPham.stream().collect(Collectors.groupingBy(SanPham::getDanhMuc,Collectors.summingDouble(sp -> sp.getGia() * sp.getSoLuongTonKho())));
        giaTriTheoDanhMuc.forEach((danhMuc, tongGiaTri) -> {
            System.out.println("Danh muc '" + danhMuc.getTenDM() + "': " + String.format("%,.0f", tongGiaTri) + " VND");
        });
    }
}