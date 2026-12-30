package baitapcuoiki;

public class SachThamKhao extends Sach {
	private double thue;

	public SachThamKhao() {
	}

	public SachThamKhao(String maSach, String tenSach, String nhaXuatBan, String ngayNhap,
						int namXuatBan, double donGia, int soLuong, double thue) 
	{
		super(maSach, tenSach, nhaXuatBan, ngayNhap, namXuatBan, donGia, soLuong);
		setThue(thue);
	}

	public double getThue() {
		return thue;
	}

	public void setThue(double thue) {
		if (thue < 0) {
			throw new IllegalArgumentException("Thue khong duoc am.");
		}
		this.thue = thue;
	}

	@Override
	public double tinhThanhTien() {
		return getSoLuong() * getDonGia() + thue;
	}

	@Override
	public String toFileString() {
		return "STK|" + getMaSach() + "|" + getTenSach() + "|" + getNhaXuatBan() + "|"
				+ getNgayNhap() + "|" + getNamXuatBan() + "|" + getDonGia() + "|"
				+ getSoLuong() + "|" + thue;
	}

	@Override
	public String toString() {
		return "SachThamKhao[" + super.toString()
				+ ", thue=" + thue
				+ ", thanhTien=" + tinhThanhTien() + ']';
	}
} //end