package baitapcuoiki;

import java.time.Year;

public abstract class Sach implements ITinhTien 
{
	private String maSach;
	private String tenSach;
	private String nhaXuatBan;
	private String ngayNhap;
	private int namXuatBan;
	private double donGia;
	private int soLuong;

	public Sach() {
	}

	public Sach(String maSach, String tenSach, String nhaXuatBan, String ngayNhap,
				int namXuatBan, double donGia, int soLuong) {
		this.maSach = maSach;
		this.tenSach = tenSach;
		this.nhaXuatBan = nhaXuatBan;
		this.ngayNhap = ngayNhap;
		setNamXuatBan(namXuatBan);
		setDonGia(donGia);
		setSoLuong(soLuong);
	}

	public String getMaSach() {
		return maSach;
	}

	public void setMaSach(String maSach) {
		this.maSach = maSach;
	}

	public String getTenSach() {
		return tenSach;
	}

	public void setTenSach(String tenSach) {
		this.tenSach = tenSach;
	}

	public String getNhaXuatBan() {
		return nhaXuatBan;
	}

	public void setNhaXuatBan(String nhaXuatBan) {
		this.nhaXuatBan = nhaXuatBan;
	}

	public String getNgayNhap() {
		return ngayNhap;
	}

	public void setNgayNhap(String ngayNhap) {
		this.ngayNhap = ngayNhap;
	}

	public int getNamXuatBan() {
		return namXuatBan;
	}

	
	public void setNamXuatBan(int namXuatBan) {
		int namHienTai = Year.now().getValue();
		if (namXuatBan < 1500 || namXuatBan > namHienTai) {
			throw new IllegalArgumentException("Nam xuat ban khong hop le (1500 - " + namHienTai + ").");
		}
		this.namXuatBan = namXuatBan;
	}

	public double getDonGia() {
		return donGia;
	}

	public void setDonGia(double donGia) {
		if (donGia <= 0) {
			throw new IllegalArgumentException("Don gia phai > 0.");
		}
		this.donGia = donGia;
	}

	public int getSoLuong() {
		return soLuong;
	}

	public void setSoLuong(int soLuong) {
		if (soLuong < 0) {
			throw new IllegalArgumentException("So luong khong duoc am.");
		}
		this.soLuong = soLuong;
	}

	public abstract String toFileString();

	@Override
	public String toString() {
		return "maSach='" + maSach + '\''
				+ ", tenSach='" + tenSach + '\''
				+ ", nhaXuatBan='" + nhaXuatBan + '\''
				+ ", ngayNhap='" + ngayNhap + '\''
				+ ", namXuatBan=" + namXuatBan
				+ ", donGia=" + donGia
				+ ", soLuong=" + soLuong;
	}
} //end class