package com.mycompany.store;

public class SanPham {
	private String maSP;
	private String tenSP;
	private String moTa;
	private double gia;
	private int soLuongTonKho;
	private DanhMuc danhMuc;
	
	public SanPham (String maSP, String tenSP, String moTa, double gia, int soLuongTonKho, DanhMuc danhMuc) {
		this.maSP = maSP;
		this.tenSP = tenSP;
		this.moTa = moTa;
		this.gia = gia;
		this.soLuongTonKho = soLuongTonKho;
		this.danhMuc = danhMuc;
	}
	public String getMaSP() {
		return maSP;
	}
	public String getTenSP() {
		return tenSP;
	}
	public String getMoTa() {
		return moTa;
	}
	public double getGia() {
		return gia;
	}
	public int getSoLuongTonKho() {
		return soLuongTonKho;
	}
	public DanhMuc getDanhMuc() {
		return danhMuc;
	}
	public void setGia(double gia) {
		this.gia = gia;
	}
	public void setMoTa(String MoTa) {
		this.moTa = moTa;
	}
	public void apDungGiamGia(double phanTramGiam) {
		if(phanTramGiam > 0 && phanTramGiam <100) {
			this.gia -= this.gia* (phanTramGiam / 100.0);
			System.out.println("Da ap dung giam gia" + phanTramGiam + "% cho san pham " + this.tenSP);
		} else {
			System.out.println("Phan tram giam gia khong hop le");
		}
	}
	@Override
	public String toString() {
		return "SanPham [maSP=" + maSP + ", tenSP=" + tenSP + ", gia=" + String.format("%,.0f", gia) + " VND, tonKho=" + soLuongTonKho + ", danhMuc=" + danhMuc + "]";
	}
}
