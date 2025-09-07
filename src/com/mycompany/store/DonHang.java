package com.mycompany.store;

import java.util.HashMap;
import java.util.Map;

public class DonHang {
    private Map<SanPham, Integer> danhSachMua; 

    public DonHang() {
        this.danhSachMua = new HashMap<>();
    }

    public void themSanPham(SanPham sp, int soLuong) {
        if (sp.getSoLuongTonKho() >= soLuong) {
            danhSachMua.put(sp, soLuong);
            System.out.println("Da them " + soLuong + " " + sp.getTenSP() + " vao don hang.");
        } else {
            System.out.println("Khong du so luong ton kho cho san pham " + sp.getTenSP());
        }
    }

    public void tinhTongTien() {
        double tongTien = 0;
        for (Map.Entry<SanPham, Integer> entry : danhSachMua.entrySet()) {
            tongTien += entry.getKey().getGia() * entry.getValue();
        }

        System.out.println("\n--- CHI TIET DON HANG ---");
        danhSachMua.forEach((sanPham, soLuong) -> {
            System.out.println("- " + sanPham.getTenSP() + " (x" + soLuong + ")");
        });
        System.out.println("==> TONG CONG: " + String.format("%,.0f", tongTien) + " VND");
    }
}