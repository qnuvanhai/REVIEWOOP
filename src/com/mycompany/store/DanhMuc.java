package com.mycompany.store;

public class DanhMuc {
	private int maDM;
	private String tenDM;
	public DanhMuc (int maDM, String tenDM) {
		this.maDM = maDM;
		this.tenDM = tenDM;
	}
	public int getMaDM() {
		return maDM;
	}
	public String getTenDM() {
		return tenDM;
	}
	@Override
	public String toString() {
		return tenDM;
	}
}
