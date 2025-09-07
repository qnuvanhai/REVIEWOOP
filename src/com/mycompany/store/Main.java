package com.mycompany.store;

public class Main {
    public static void main(String[] args) {
        QuanLyCuaHang store = new QuanLyCuaHang();
        DanhMuc dienTu = new DanhMuc(1, "Dien tu");
        DanhMuc sach = new DanhMuc(2, "Sach");

        store.themSanPham(new SanPham("SP01", "Laptop Dell XPS", "Laptop cao cap", 30000000, 10, dienTu));
        store.themSanPham(new SanPham("SP02", "Dac Nhan Tam", "Sach ky nang song", 120000, 100, sach));
        store.themSanPham(new SanPham("SP03", "iPhone 15 Pro", "Dien thoai Apple", 25000000, 20, dienTu));
        store.themSanPham(new SanPham("SP04", "Nha Gia Kim", "Tieu thuyet", 150000, 50, sach));

        System.out.println("--- YEU CAU 1: CAP NHAT SAN PHAM ---");
        SanPham spCanUpdate = store.timSanPham("SP01");
        if (spCanUpdate != null) {
            System.out.println("Thong tin cu: " + spCanUpdate);
            spCanUpdate.setGia(29500000);
            spCanUpdate.setMoTa("Laptop Dell XPS 13 a new model");
            System.out.println("Thong tin moi: " + spCanUpdate);
        }
        System.out.println("\n============================================\n");

        System.out.println("--- YEU CAU 2: HIEN THI DANH SACH ---");
        store.hienThiSanPham("gia");
        System.out.println(); 
        store.hienThiSanPham("danhmuc");
        System.out.println("\n============================================\n");

        System.out.println("--- YEU CAU 3: TINH GIA TRI TON KHO ---");
        store.tinhGiaTriTonKho();
        System.out.println("\n============================================\n");

                System.out.println("--- YEU CAU 4: AP DUNG GIAM GIA ---");
        SanPham spGiamGia = store.timSanPham("SP03");
        if (spGiamGia != null) {
            System.out.println("Gia goc: " + String.format("%,.0f", spGiamGia.getGia()) + " VND");
            spGiamGia.apDungGiamGia(10); 
            System.out.println("Gia sau khi giam: " + String.format("%,.0f", spGiamGia.getGia()) + " VND");
        }
        System.out.println("\n============================================\n");
        
        System.out.println("--- YEU CAU 5: DAT HANG ---");
        DonHang donHang = new DonHang();
        donHang.themSanPham(store.timSanPham("SP04"), 2); 
        donHang.themSanPham(store.timSanPham("SP03"), 1); 
        donHang.tinhTongTien();
    }
}